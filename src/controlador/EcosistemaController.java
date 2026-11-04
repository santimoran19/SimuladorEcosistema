package controlador;

import dao.ArchivoInvalidoException;
import dao.EcosistemaDAO;
import java.util.ArrayList;
import modelo.Clima;
import modelo.Ecosistema;
import modelo.Entidad;
import modelo.Reporte;
import vista.VistaPrincipal;

public class EcosistemaController {
    private VistaPrincipal vista;
    private EcosistemaDAO dao;
    private Ecosistema modelo;

    private static final int MIN_PLANTAS = 5,  MAX_PLANTAS = 30;
    private static final int MIN_CONEJOS = 2,  MAX_CONEJOS = 15;
    private static final int MIN_LOBOS   = 1,  MAX_LOBOS   = 5;
    private static final int MIN_TURNOS  = 10, MAX_TURNOS  = 50;
    private static final int MIN_ENERGIA = 10, MAX_ENERGIA = 100;

    public EcosistemaController(VistaPrincipal vista, EcosistemaDAO dao) {
        this.vista = vista;
        this.dao = dao;
    }

    public void iniciar() {
        vista.habilitarRetomar(dao.existeGuardado());
        try {
            Ecosistema guardado = dao.cargar();

            if (guardado == null) {
                modelo = null;
                refrescarVista();
                vista.irAConfiguracion();
                vista.mostrarMensaje("Bienvenido/a. Configurá la simulación y tocá «Comenzar simulación».");
            } else {
                modelo = guardado;
                refrescarVista();
                vista.irASimulacion();
                vista.mostrarMensaje("Se retomó la simulación guardada: turno " + modelo.getTurnoActual()
                        + " de " + modelo.getTurnosTotales() + ".");
            }
        } catch (ArchivoInvalidoException e) {
            modelo = null;
            refrescarVista();
            vista.irAConfiguracion();
            vista.mostrarError("No se pudo retomar la simulación guardada: " + e.getMessage()
                    + ".\nEmpezá una simulación nueva.");
        }
    }

    public void comenzarSimulacion(String plantasTexto, String conejosTexto, String lobosTexto,
            String climaTexto, String turnosTexto) {
        Integer plantas = leerEntero(plantasTexto, "Plantas", MIN_PLANTAS, MAX_PLANTAS);
        if (plantas == null) { return; }
        Integer conejos = leerEntero(conejosTexto, "Conejos", MIN_CONEJOS, MAX_CONEJOS);
        if (conejos == null) { return; }
        Integer lobos = leerEntero(lobosTexto, "Lobos", MIN_LOBOS, MAX_LOBOS);
        if (lobos == null) { return; }
        Integer turnos = leerEntero(turnosTexto, "Turnos", MIN_TURNOS, MAX_TURNOS);
        if (turnos == null) { return; }
        Clima clima = leerClima(climaTexto);
        if (clima == null) {
            vista.mostrarErrorConfig("Clima: elegí un clima de la lista.");
            return;
        }
        vista.mostrarErrorConfig("");

        modelo = new Ecosistema(clima, turnos);
        modelo.crearPoblacionInicial(plantas, conejos, lobos);

        guardarCambios();
        refrescarVista();
        vista.irASimulacion();
        vista.mostrarMensaje("Simulación iniciada: " + plantas + " plantas, " + conejos + " conejos, "
                + lobos + " lobos, clima " + clima + ", " + turnos + " turnos.");
    }

    public void avanzarTurno() {
        if (!hayEnCurso()) { return; }

        ArrayList<String> eventos = modelo.procesarTurno();

        guardarCambios();
        refrescarVista();

        if (modelo.haTerminado()) {
            vista.mostrarMensaje("La simulación terminó en el turno " + modelo.getTurnoActual() + ".");
            verReporte();
        } else {
            vista.mostrarMensaje("Turno " + modelo.getTurnoActual() + " procesado: "
                    + eventos.size() + " evento(s).");
        }
    }

    public void cambiarClima(String climaTexto) {
        if (!puedeIntervenirAhora()) { return; }

        Clima nuevo = leerClima(climaTexto);
        if (nuevo == null) {
            vista.mostrarError("Elegí un clima de la lista.");
            return;
        }
        if (nuevo == modelo.getClimaActual()) {
            vista.mostrarError("El clima ya es " + nuevo + ". Elegí uno distinto.");
            return;
        }
        if (!vista.confirmar("¿Cambiar el clima a " + nuevo + "?")) {
            vista.mostrarMensaje("Cambio de clima cancelado.");
            return;
        }

        modelo.cambiarClima(nuevo);
        modelo.marcarIntervencion();
        guardarCambios();
        refrescarVista();
        vista.mostrarMensaje("El clima cambió a " + nuevo + ".");
    }

    public void agregarEntidad(String tipo, String energiaTexto) {
        if (!puedeIntervenirAhora()) { return; }

        if (tipo == null || tipo.trim().isEmpty()) {
            vista.mostrarError("Elegí qué entidad agregar.");
            return;
        }

        if (tipo.equals("Lobo") && !modelo.puedeAgregarLobo()) {
            vista.mostrarError("No se pueden agregar más lobos: el máximo es " + Ecosistema.MAX_LOBOS
                    + " en toda la simulación.");
            return;
        }

        boolean elegida = !energiaTexto.trim().isEmpty();
        int energia = 0;
        if (elegida) {
            Integer valor = parsearEntero(energiaTexto);
            if (valor == null) {
                vista.mostrarError("La energía tiene que ser un número entero (o dejala vacía para que sea al azar).");
                return;
            }
            if (valor < MIN_ENERGIA || valor > MAX_ENERGIA) {
                vista.mostrarError("La energía tiene que estar entre " + MIN_ENERGIA + " y " + MAX_ENERGIA + ".");
                return;
            }
            energia = valor;
        }

        String detalle = elegida ? " con energía " + energia : " con energía al azar";
        if (!vista.confirmar("¿Agregar " + tipo.toLowerCase() + detalle + "?")) {
            vista.mostrarMensaje("Se canceló: no se agregó nada.");
            return;
        }

        Entidad nueva;
        if (elegida) {
            nueva = modelo.agregarEntidad(tipo, energia);
        } else {
            nueva = modelo.agregarEntidad(tipo);
        }
        if (nueva == null) {
            vista.mostrarError("No se pudo agregar la entidad.");
            return;
        }
        modelo.marcarIntervencion();
        guardarCambios();
        refrescarVista();
        vista.mostrarMensaje("Se agregó " + nueva.getTipo().toLowerCase() + " '" + nueva.getNombre()
                + "' (energía " + (int) nueva.getEnergia() + ").");
    }

    public void nuevaSimulacion() {
        if (modelo != null && !modelo.haTerminado()) {
            boolean seguir = vista.confirmar("Hay una simulación en curso (turno " + modelo.getTurnoActual()
                    + " de " + modelo.getTurnosTotales() + ").\nSi empezás una nueva, se pierde el avance de la actual."
                    + "\n¿Querés empezar una nueva?");
            if (!seguir) {
                return;
            }
        }
        vista.irAConfiguracion();
        vista.mostrarMensaje("Configurá la nueva simulación.");
    }

    public void retomarSimulacion() {
        if (modelo == null) {
            try {
                Ecosistema guardado = dao.cargar();
                if (guardado == null) {
                    vista.habilitarRetomar(false);
                    vista.mostrarError("No hay ninguna simulación guardada.");
                    return;
                }
                modelo = guardado;
            } catch (ArchivoInvalidoException e) {
                vista.mostrarError("No se pudo retomar la simulación guardada: " + e.getMessage() + ".");
                return;
            }
        }
        refrescarVista();
        vista.irASimulacion();
        vista.mostrarMensaje("Simulación retomada: turno " + modelo.getTurnoActual()
                + " de " + modelo.getTurnosTotales() + ".");
    }

    public void verSimulacion() {
        refrescarVista();
        vista.irASimulacion();
        if (modelo == null) {
            vista.mostrarMensaje("Todavía no hay una simulación en curso.");
        }
    }

    public void verReporte() {
        if (modelo == null) {
            vista.mostrarError("Todavía no hay una simulación: no hay reporte para mostrar.");
            return;
        }
        if (!modelo.haTerminado()) {
            vista.mostrarError("El reporte final se genera cuando termina la simulación (va por el turno "
                    + modelo.getTurnoActual() + " de " + modelo.getTurnosTotales() + ").");
            return;
        }

        Reporte r = modelo.generarReporte();

        String causa;
        String detalleCausa;
        if (r.isColapso()) {
            causa = "COLAPSO del ecosistema en el turno " + r.getTurnoFinal();
            detalleCausa = "Se extinguieron: " + unir(r.getExtinguidas()) + ".";
        } else {
            causa = "Se completaron los " + r.getTurnoFinal() + " turnos configurados";
            detalleCausa = "El ecosistema sobrevivió: " + modelo.getPlantas().size() + " plantas, "
                    + modelo.getConejos().size() + " conejos y " + modelo.getLobos().size() + " lobos.";
        }

        String actividad;
        if (r.getEventosMayorActividad() == 0) {
            actividad = "Turno de mayor actividad: no hubo eventos.";
        } else {
            actividad = "Turno de mayor actividad: turno " + r.getTurnoMayorActividad()
                    + " (" + r.getEventosMayorActividad() + " eventos).";
        }

        String cazador;
        if (r.getCazadorNombre() == null) {
            cazador = "Lobo con más cacerías exitosas: no hubo lobos.";
        } else {
            cazador = "Lobo con más cacerías exitosas: " + r.getCazadorNombre()
                    + " (" + r.getCazadorExitos() + " cacerías).";
        }

        ArrayList<Object[]> longevos = new ArrayList<>();
        ArrayList<Object[]> nacMuertes = new ArrayList<>();
        ArrayList<Object[]> maxMin = new ArrayList<>();
        String[] poblaciones = {"Plantas", "Conejos", "Lobos"};
        for (int i = 0; i < Reporte.TIPOS.length; i++) {
            if (r.getLongevoNombre(i) == null) {
                longevos.add(new Object[]{Reporte.TIPOS[i], "(no hubo ejemplares)", "-"});
            } else {
                longevos.add(new Object[]{Reporte.TIPOS[i], r.getLongevoNombre(i), r.getLongevoEdad(i)});
            }
            nacMuertes.add(new Object[]{poblaciones[i], r.getNacimientos(i), r.getMuertes(i)});
            maxMin.add(new Object[]{poblaciones[i], r.getMaximo(i), r.getTurnoMaximo(i),
                r.getMinimo(i), r.getTurnoMinimo(i)});
        }
        ArrayList<Object[]> historial = new ArrayList<>();
        for (int[] fila : r.getHistorial()) {
            historial.add(new Object[]{fila[0], fila[1], fila[2], fila[3]});
        }

        vista.cargarReporte(causa, detalleCausa, actividad, cazador, longevos, nacMuertes, maxMin, historial);
        vista.irAReporte();
    }

    private void refrescarVista() {
        if (modelo == null) {
            vista.mostrarSinSimulacion();
            return;
        }
        vista.actualizarEstado(modelo.getTurnoActual(), modelo.getTurnosTotales(),
                modelo.getClimaActual().name(), modelo.getPlantas().size(),
                modelo.getConejos().size(), modelo.getLobos().size());

        ArrayList<Object[]> filas = new ArrayList<>();
        for (Entidad e : modelo.getPlantas()) { filas.add(armarFila(e)); }
        for (Entidad e : modelo.getConejos()) { filas.add(armarFila(e)); }
        for (Entidad e : modelo.getLobos())   { filas.add(armarFila(e)); }
        vista.actualizarEntidades(filas);

        vista.actualizarEventos(modelo.getEventosTurno());

        boolean terminada = modelo.haTerminado();
        vista.actualizarIntervencion(modelo.puedeIntervenir(), textoIntervencion());
        vista.habilitarAvanzar(!terminada);
        vista.habilitarReporte(terminada);
    }

    private Object[] armarFila(Entidad e) {
        return new Object[]{e.getTipo(), e.getNombre(), (int) e.getEnergia(), e.getEdad(), e.getDetalle()};
    }

    private String textoIntervencion() {
        if (modelo.haTerminado()) {
            return "La simulación terminó: ya no se puede intervenir.";
        }
        String lobos = " Lobos creados: " + modelo.getLobosCreados() + " de " + Ecosistema.MAX_LOBOS + ".";
        if (modelo.puedeIntervenir()) {
            return "¡Podés intervenir ahora! Elegí una acción o avanzá sin intervenir." + lobos;
        }
        int faltan = modelo.turnosParaIntervenir();
        if (modelo.getTurnoActual() > 0 && modelo.getTurnoActual() % Ecosistema.TURNOS_ENTRE_INTERVENCIONES == 0) {
            return "Ya interviniste en este turno. Próxima intervención en " + faltan + " turnos." + lobos;
        }
        return "Intervención no disponible: faltan " + faltan + (faltan == 1 ? " turno." : " turnos.") + lobos;
    }

    private boolean hayEnCurso() {
        if (modelo == null) {
            vista.mostrarError("No hay una simulación en curso. Configurá una desde «Nueva simulación».");
            return false;
        }
        if (modelo.haTerminado()) {
            vista.mostrarError("La simulación ya terminó. Mirá el reporte final o empezá una nueva.");
            return false;
        }
        return true;
    }

    private boolean puedeIntervenirAhora() {
        if (!hayEnCurso()) { return false; }
        if (!modelo.puedeIntervenir()) {
            if (modelo.isIntervencionUsada()) {
                vista.mostrarError("Ya interviniste en este turno. Avanzá al siguiente.");
            } else {
                vista.mostrarError("Solo se puede intervenir cada " + Ecosistema.TURNOS_ENTRE_INTERVENCIONES
                        + " turnos. Faltan " + modelo.turnosParaIntervenir() + ".");
            }
            return false;
        }
        return true;
    }

    private void guardarCambios() {
        boolean salioBien = dao.guardar(modelo);
        vista.habilitarRetomar(salioBien || dao.existeGuardado());
        if (!salioBien) {
            vista.mostrarError("No se pudo guardar la simulación. Podés seguir jugando, "
                    + "pero no se va a poder retomar después.");
        }
    }

    private Integer leerEntero(String texto, String campo, int min, int max) {
        if (texto == null || texto.trim().isEmpty()) {
            vista.mostrarErrorConfig(campo + ": el campo está vacío. Ingresá un número entre " + min + " y " + max + ".");
            return null;
        }
        Integer valor = parsearEntero(texto);
        if (valor == null) {
            vista.mostrarErrorConfig(campo + ": tiene que ser un número entero (sin letras ni decimales).");
            return null;
        }
        if (valor < min || valor > max) {
            vista.mostrarErrorConfig(campo + ": tiene que estar entre " + min + " y " + max + ".");
            return null;
        }
        return valor;
    }

    private Integer parsearEntero(String texto) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Clima leerClima(String texto) {
        if (texto == null) {
            return null;
        }
        try {
            return Clima.valueOf(texto.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private String unir(ArrayList<String> palabras) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabras.size(); i++) {
            if (i > 0) {
                sb.append(i == palabras.size() - 1 ? " y " : ", ");
            }
            sb.append(palabras.get(i));
        }
        return sb.toString();
    }
}
