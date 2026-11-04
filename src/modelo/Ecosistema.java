package modelo;

import java.util.ArrayList;
import java.util.Random;

public class Ecosistema {
    public static final int MAX_LOBOS = 5;
    public static final int TURNOS_ENTRE_INTERVENCIONES = 3;

    private ArrayList<Planta> plantas;
    private ArrayList<Conejo> conejos;
    private ArrayList<Lobo> lobos;
    private Clima climaActual;
    private int turnoActual;
    private int turnosTotales;

    private Random random;
    private int contadorNombres;
    private int lobosCreados;
    private boolean intervencionUsada;

    private ArrayList<String> eventosTurno;

    private Estadisticas estadisticas;

    private String[] nombresPlantas = {"Helecho", "Trebol", "Pasto", "Menta", "Ortiga"};
    private String[] nombresConejos = {"Blas", "Luna", "Topo", "Rex", "Copito", "Tambor"};
    private String[] nombresLobos = {"Fang", "Sombra", "Colmillo", "Aullido", "Niebla"};

    public Ecosistema(Clima climaInicial, int turnosTotales) {
        plantas = new ArrayList<>();
        conejos = new ArrayList<>();
        lobos = new ArrayList<>();
        climaActual = climaInicial;
        this.turnosTotales = turnosTotales;
        turnoActual = 0;
        random = new Random();
        eventosTurno = new ArrayList<>();
        estadisticas = new Estadisticas();
    }

    public void crearPoblacionInicial(int cantPlantas, int cantConejos, int cantLobos) {
        for (int i = 0; i < cantPlantas; i++) {
            agregarEntidad("Planta");
        }
        for (int i = 0; i < cantConejos; i++) {
            agregarEntidad("Conejo");
        }
        for (int i = 0; i < cantLobos; i++) {
            agregarEntidad("Lobo");
        }
    }

    public ArrayList<String> procesarTurno() {
        if (haTerminado()) {
            return new ArrayList<>(eventosTurno);
        }
        turnoActual++;
        eventosTurno = new ArrayList<>();
        intervencionUsada = false;

        ArrayList<Reproducible> reproducibles = new ArrayList<>();
        for (Planta p : plantas) {
            reproducibles.add(p);
        }
        for (Conejo c : conejos) {
            reproducibles.add(c);
        }
        for (Reproducible r : reproducibles) {
            r.intentarReproduccion(this);
        }

        for (Conejo c : conejos) {
            if (c.estaVivo()) {
                c.actuar(this);
            }
        }

        for (Lobo l : lobos) {
            if (l.estaVivo()) {
                l.actuar(this);
            }
        }

        for (Planta p : plantas) {
            if (p.isViva()) {
                p.envejecer();
            }
        }
        for (Conejo c : conejos) {
            if (c.estaVivo()) {
                c.envejecer();
            }
        }
        for (Lobo l : lobos) {
            if (l.estaVivo()) {
                l.envejecer();
            }
        }
        aplicarEfectosClima();

        for (Planta p : plantas) {
            if (p.isViva() && p.getEnergia() <= 0) {
                p.setViva(false);
                registrarEvento("Planta '" + p.getNombre() + "' se secó");
            }
        }
        for (Conejo c : conejos) {
            if (c.estaVivo() && c.verificarMuerte()) {
                registrarEvento("Conejo '" + c.getNombre() + "' murió de inanición");
            }
        }
        for (Lobo l : lobos) {
            if (l.estaVivo() && l.verificarMuerte()) {
                registrarEvento("Lobo '" + l.getNombre() + "' murió de inanición");
            }
        }

        limpiarMuertos();

        if (eventosTurno.isEmpty()) {
            eventosTurno.add("(no hubo eventos en este turno)");
            estadisticas.registrarTurno(turnoActual, 0, plantas.size(), conejos.size(), lobos.size());
        } else {
            estadisticas.registrarTurno(turnoActual, eventosTurno.size(), plantas.size(), conejos.size(), lobos.size());
        }
        return new ArrayList<>(eventosTurno);
    }

    private void aplicarEfectosClima() {
        switch (climaActual) {
            case SOLEADO:
                modificarEnergiaConejos(5);
                break;
            case LLUVIOSO:
                modificarEnergiaConejos(3);
                modificarEnergiaLobos(-5);
                break;
            case SEQUIA:
                modificarEnergiaConejos(-5);
                break;
            case INVIERNO:
                modificarEnergiaConejos(-8);
                break;
        }
    }

    private void modificarEnergiaConejos(double cantidad) {
        for (Conejo c : conejos) {
            if (c.estaVivo()) {
                c.setEnergia(c.getEnergia() + cantidad);
            }
        }
    }

    private void modificarEnergiaLobos(double cantidad) {
        for (Lobo l : lobos) {
            if (l.estaVivo()) {
                l.setEnergia(l.getEnergia() + cantidad);
            }
        }
    }

    private void limpiarMuertos() {
        for (int i = plantas.size() - 1; i >= 0; i--) {
            if (!plantas.get(i).isViva()) {
                estadisticas.registrarMuerte(plantas.get(i));
                plantas.remove(i);
            }
        }
        for (int i = conejos.size() - 1; i >= 0; i--) {
            if (!conejos.get(i).estaVivo()) {
                estadisticas.registrarMuerte(conejos.get(i));
                conejos.remove(i);
            }
        }
        for (int i = lobos.size() - 1; i >= 0; i--) {
            if (!lobos.get(i).estaVivo()) {
                estadisticas.registrarMuerte(lobos.get(i));
                lobos.remove(i);
            }
        }
    }

    public void registrarEvento(String texto) {
        eventosTurno.add(texto);
    }

    public int aleatorio(int limite) {
        return random.nextInt(limite);
    }

    public String generarNombre(String tipo) {
        contadorNombres++;
        String base;
        if (tipo.equalsIgnoreCase("planta")) {
            base = nombresPlantas[random.nextInt(nombresPlantas.length)];
        } else if (tipo.equalsIgnoreCase("conejo")) {
            base = nombresConejos[random.nextInt(nombresConejos.length)];
        } else {
            base = nombresLobos[random.nextInt(nombresLobos.length)];
        }
        return base + "-" + contadorNombres;
    }

    public void agregarNacimiento(Planta nueva) {
        plantas.add(nueva);
        estadisticas.registrarNacimiento(nueva);
    }

    public void agregarNacimiento(Conejo nuevo) {
        conejos.add(nuevo);
        estadisticas.registrarNacimiento(nuevo);
    }

    public Entidad agregarEntidad(String tipo) {
        double energia = 0;
        if (tipo.equalsIgnoreCase("planta")) {
            energia = random.nextInt(31) + 30;
        } else if (tipo.equalsIgnoreCase("conejo")) {
            energia = random.nextInt(31) + 40;
        } else if (tipo.equalsIgnoreCase("lobo")) {
            energia = random.nextInt(31) + 50;
        }
        return agregarEntidad(tipo, energia);
    }

    public Entidad agregarEntidad(String tipo, double energia) {
        if (tipo.equalsIgnoreCase("planta")) {
            Planta nueva;
            if (random.nextInt(100) < 20) {
                nueva = new PlantaVenenosa(generarNombre("planta"), energia, random.nextInt(5) + 1);
            } else {
                nueva = new Planta(generarNombre("planta"), energia, random.nextInt(5) + 1);
            }
            plantas.add(nueva);
            return nueva;

        } else if (tipo.equalsIgnoreCase("conejo")) {
            Conejo nuevo = new Conejo(generarNombre("conejo"), energia);
            conejos.add(nuevo);
            return nuevo;

        } else if (tipo.equalsIgnoreCase("lobo")) {
            if (!puedeAgregarLobo()) {
                return null;
            }
            Lobo nuevo = new Lobo(generarNombre("lobo"), energia);
            lobos.add(nuevo);
            lobosCreados++;
            return nuevo;
        }
        return null;
    }

    public void cambiarClima(Clima nuevo) {
        climaActual = nuevo;
    }

    public boolean puedeAgregarLobo() {
        return lobosCreados < MAX_LOBOS;
    }

    public boolean ecosistemaColapsado() {
        return plantas.isEmpty() || conejos.isEmpty() || lobos.isEmpty();
    }

    public boolean haTerminado() {
        return turnoActual > 0 && (turnoActual >= turnosTotales || ecosistemaColapsado());
    }

    public boolean puedeIntervenir() {
        return !haTerminado() && turnoActual > 0
                && turnoActual % TURNOS_ENTRE_INTERVENCIONES == 0 && !intervencionUsada;
    }

    public int turnosParaIntervenir() {
        int resto = turnoActual % TURNOS_ENTRE_INTERVENCIONES;
        if (turnoActual > 0 && resto == 0) {
            return intervencionUsada ? TURNOS_ENTRE_INTERVENCIONES : 0;
        }
        return TURNOS_ENTRE_INTERVENCIONES - resto;
    }

    public void marcarIntervencion() {
        intervencionUsada = true;
    }

    public Reporte generarReporte() {
        return estadisticas.calcularReporte(this);
    }

    public ArrayList<Planta> getPlantas() {
        return plantas;
    }

    public ArrayList<Conejo> getConejos() {
        return conejos;
    }

    public ArrayList<Lobo> getLobos() {
        return lobos;
    }

    public Clima getClimaActual() {
        return climaActual;
    }

    public int getTurnoActual() {
        return turnoActual;
    }

    public int getTurnosTotales() {
        return turnosTotales;
    }

    public int getLobosCreados() {
        return lobosCreados;
    }

    public int getContadorNombres() {
        return contadorNombres;
    }

    public boolean isIntervencionUsada() {
        return intervencionUsada;
    }

    public ArrayList<String> getEventosTurno() {
        return new ArrayList<>(eventosTurno);
    }

    public Estadisticas getEstadisticas() {
        return estadisticas;
    }

    public void setTurnoActual(int turnoActual) {
        this.turnoActual = Math.max(0, turnoActual);
    }

    public void setLobosCreados(int lobosCreados) {
        this.lobosCreados = Math.max(0, lobosCreados);
    }

    public void setContadorNombres(int contadorNombres) {
        this.contadorNombres = Math.max(0, contadorNombres);
    }

    public void setIntervencionUsada(boolean intervencionUsada) {
        this.intervencionUsada = intervencionUsada;
    }

    public void setEventosTurno(ArrayList<String> eventos) {
        this.eventosTurno = new ArrayList<>(eventos);
    }
}
