package dao;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import modelo.Clima;
import modelo.Ecosistema;
import modelo.Entidad;
import modelo.Estadisticas;
import modelo.FabricaEntidades;
import modelo.Lobo;

public class EcosistemaDAO {
    private static final String ARCHIVO = "ecosistema_guardado.txt";
    private static final String SEPARADOR = ";";
    private static final String MARCA = "ECOSISTEMA";
    private static final String VERSION = "1";

    public boolean existeGuardado() {
        return new File(ARCHIVO).exists();
    }

    public boolean guardar(Ecosistema eco) {
        File temporal = new File(ARCHIVO + ".tmp");
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(temporal, StandardCharsets.UTF_8))) {
            Estadisticas est = eco.getEstadisticas();

            linea(escritor, MARCA, VERSION);
            linea(escritor, "CLIMA", eco.getClimaActual().name());
            linea(escritor, "TURNO", eco.getTurnoActual());
            linea(escritor, "TURNOS_TOTALES", eco.getTurnosTotales());
            linea(escritor, "LOBOS_CREADOS", eco.getLobosCreados());
            linea(escritor, "CONTADOR_NOMBRES", eco.getContadorNombres());
            linea(escritor, "INTERVENCION_USADA", eco.isIntervencionUsada());
            linea(escritor, "NACIMIENTOS", est.getNacimientosPlantas(), est.getNacimientosConejos());
            linea(escritor, "MUERTES", est.getMuertesPlantas(), est.getMuertesConejos(), est.getMuertesLobos());
            linea(escritor, "ACTIVIDAD", est.getTurnoMayorActividad(), est.getMaxEventos());

            guardarRecord(escritor, "REC_PLANTA", est.getPlantaMasLongeva());
            guardarRecord(escritor, "REC_CONEJO", est.getConejoMasLongevo());
            guardarRecord(escritor, "REC_LOBO", est.getLoboMasLongevo());
            Lobo cazador = est.getMejorCazador();
            if (cazador != null) {
                linea(escritor, "REC_CAZADOR", limpiar(cazador.getNombre()), cazador.getEdad(), cazador.getExitosCaza());
            }

            for (int i = 0; i < est.getHistorialPlantas().size(); i++) {
                linea(escritor, "HISTORIAL", est.getHistorialPlantas().get(i),
                        est.getHistorialConejos().get(i), est.getHistorialLobos().get(i));
            }

            for (String evento : eco.getEventosTurno()) {
                linea(escritor, "EVENTO", limpiar(evento));
            }

            ArrayList<Entidad> vivas = new ArrayList<>();
            vivas.addAll(eco.getPlantas());
            vivas.addAll(eco.getConejos());
            vivas.addAll(eco.getLobos());
            for (Entidad e : vivas) {
                linea(escritor, "ENTIDAD", e.getTipo(), limpiar(e.getNombre()),
                        e.getEnergia(), e.getEdad(), e.getDatoEspecifico());
            }
        } catch (IOException e) {
            return false;
        }

        try {
            Files.move(temporal.toPath(), new File(ARCHIVO).toPath(), StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public Ecosistema cargar() throws ArchivoInvalidoException {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            return null;
        }

        Ecosistema eco = null;
        Clima clima = null;
        int turno = -1;
        int turnosTotales = -1;
        Estadisticas est = null;
        ArrayList<String> eventos = new ArrayList<>();
        ArrayList<Entidad> entidades = new ArrayList<>();
        int numero = 0;

        try (BufferedReader lector = new BufferedReader(new FileReader(archivo, StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                numero++;
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] p = linea.split(SEPARADOR, -1);
                try {
                    if (numero == 1) {
                        if (!p[0].equals(MARCA) || !p[1].equals(VERSION)) {
                            throw new ArchivoInvalidoException("no es un archivo de simulación válido");
                        }
                        continue;
                    }
                    switch (p[0]) {
                        case "CLIMA":
                            clima = Clima.valueOf(p[1]);
                            break;
                        case "TURNO":
                            turno = Integer.parseInt(p[1]);
                            break;
                        case "TURNOS_TOTALES":
                            turnosTotales = Integer.parseInt(p[1]);
                            break;
                        default:

                            if (eco == null) {
                                if (clima == null || turnosTotales < 0) {
                                    throw new ArchivoInvalidoException("faltan datos al principio del archivo");
                                }
                                eco = new Ecosistema(clima, turnosTotales);
                                est = eco.getEstadisticas();
                            }
                            interpretar(p, eco, est, eventos, entidades);
                    }
                } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
                    throw new ArchivoInvalidoException("la línea " + numero + " está mal escrita");
                }
            }
        } catch (IOException e) {
            throw new ArchivoInvalidoException("no se pudo leer el archivo (" + e.getMessage() + ")");
        }

        validar(eco, clima, turno, turnosTotales);
        eco.setTurnoActual(turno);
        eco.setEventosTurno(eventos);
        for (Entidad e : entidades) {
            agregarAlEcosistema(eco, e);
        }
        if (est.getHistorialPlantas().size() != turno) {
            throw new ArchivoInvalidoException("el historial no coincide con el turno guardado");
        }
        return eco;
    }

    private void interpretar(String[] p, Ecosistema eco, Estadisticas est,
            ArrayList<String> eventos, ArrayList<Entidad> entidades) throws ArchivoInvalidoException {
        switch (p[0]) {
            case "LOBOS_CREADOS":
                eco.setLobosCreados(Integer.parseInt(p[1]));
                break;
            case "CONTADOR_NOMBRES":
                eco.setContadorNombres(Integer.parseInt(p[1]));
                break;
            case "INTERVENCION_USADA":
                eco.setIntervencionUsada(Boolean.parseBoolean(p[1]));
                break;
            case "NACIMIENTOS":
                est.setNacimientos(Integer.parseInt(p[1]), Integer.parseInt(p[2]));
                break;
            case "MUERTES":
                est.setMuertes(Integer.parseInt(p[1]), Integer.parseInt(p[2]), Integer.parseInt(p[3]));
                break;
            case "ACTIVIDAD":
                est.setActividad(Integer.parseInt(p[1]), Integer.parseInt(p[2]));
                break;
            case "REC_PLANTA":
                est.setPlantaMasLongeva(record("Planta", p[1], Integer.parseInt(p[2]), 1));
                break;
            case "REC_CONEJO":
                est.setConejoMasLongevo(record("Conejo", p[1], Integer.parseInt(p[2]), 0));
                break;
            case "REC_LOBO":
                est.setLoboMasLongevo(record("Lobo", p[1], Integer.parseInt(p[2]), 0));
                break;
            case "REC_CAZADOR":
                est.setMejorCazador((Lobo) record("Lobo", p[1], Integer.parseInt(p[2]), Integer.parseInt(p[3])));
                break;
            case "HISTORIAL":
                est.getHistorialPlantas().add(Integer.parseInt(p[1]));
                est.getHistorialConejos().add(Integer.parseInt(p[2]));
                est.getHistorialLobos().add(Integer.parseInt(p[3]));
                break;
            case "EVENTO":
                eventos.add(p[1]);
                break;
            case "ENTIDAD":
                Entidad e = FabricaEntidades.crear(p[1], p[2], Double.parseDouble(p[3]),
                        Integer.parseInt(p[4]), Integer.parseInt(p[5]));
                if (e == null) {
                    throw new ArchivoInvalidoException("tipo de entidad desconocido: " + p[1]);
                }
                entidades.add(e);
                break;
            default:
                throw new IllegalArgumentException("dato desconocido: " + p[0]);
        }
    }

    private void validar(Ecosistema eco, Clima clima, int turno, int turnosTotales) throws ArchivoInvalidoException {
        if (eco == null || clima == null || turno < 0 || turnosTotales < 10 || turnosTotales > 50) {
            throw new ArchivoInvalidoException("faltan datos o están fuera de rango");
        }
        if (turno > turnosTotales) {
            throw new ArchivoInvalidoException("el turno guardado supera los turnos totales");
        }
    }

    private void agregarAlEcosistema(Ecosistema eco, Entidad e) {
        if (e instanceof modelo.Planta) {
            eco.getPlantas().add((modelo.Planta) e);
        } else if (e instanceof modelo.Conejo) {
            eco.getConejos().add((modelo.Conejo) e);
        } else if (e instanceof Lobo) {
            eco.getLobos().add((Lobo) e);
        }
    }

    private Entidad record(String tipo, String nombre, int edad, int dato) {
        Entidad e = FabricaEntidades.crear(tipo, nombre, 0, edad, dato);
        if (e != null) {
            e.setViva(false);
        }
        return e;
    }

    private void guardarRecord(BufferedWriter escritor, String clave, Entidad e) throws IOException {
        if (e != null) {
            linea(escritor, clave, limpiar(e.getNombre()), e.getEdad());
        }
    }

    private void linea(BufferedWriter escritor, String clave, Object... datos) throws IOException {
        StringBuilder sb = new StringBuilder(clave);
        for (Object d : datos) {
            sb.append(SEPARADOR).append(d);
        }
        escritor.write(sb.toString());
        escritor.newLine();
    }

    private String limpiar(String texto) {
        return texto.replace(SEPARADOR, ",").replace("\n", " ");
    }
}
