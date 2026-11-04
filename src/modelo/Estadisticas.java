package modelo;

import java.util.ArrayList;

public class Estadisticas {
    private int nacimientosPlantas;
    private int nacimientosConejos;
    private int muertesPlantas;
    private int muertesConejos;
    private int muertesLobos;

    private int turnoMayorActividad;
    private int maxEventos;

    private Entidad plantaMasLongeva;
    private Entidad conejoMasLongevo;
    private Entidad loboMasLongevo;
    private Lobo mejorCazador;

    private ArrayList<Integer> historialPlantas = new ArrayList<>();
    private ArrayList<Integer> historialConejos = new ArrayList<>();
    private ArrayList<Integer> historialLobos = new ArrayList<>();

    public void registrarNacimiento(Entidad e) {
        if (e instanceof Planta) {
            nacimientosPlantas++;
        } else if (e instanceof Conejo) {
            nacimientosConejos++;
        }
    }

    public void registrarMuerte(Entidad e) {
        if (e instanceof Planta) {
            muertesPlantas++;
        } else if (e instanceof Conejo) {
            muertesConejos++;
        } else if (e instanceof Lobo) {
            muertesLobos++;
        }
        revisarRecords(e);
    }

    public void registrarTurno(int turno, int eventos, int plantas, int conejos, int lobos) {
        if (eventos > maxEventos) {
            maxEventos = eventos;
            turnoMayorActividad = turno;
        }
        historialPlantas.add(plantas);
        historialConejos.add(conejos);
        historialLobos.add(lobos);
    }

    private void revisarRecords(Entidad e) {
        if (e instanceof Planta) {
            if (plantaMasLongeva == null || e.getEdad() > plantaMasLongeva.getEdad()) {
                plantaMasLongeva = e;
            }
        } else if (e instanceof Conejo) {
            if (conejoMasLongevo == null || e.getEdad() > conejoMasLongevo.getEdad()) {
                conejoMasLongevo = e;
            }
        } else if (e instanceof Lobo) {
            if (loboMasLongevo == null || e.getEdad() > loboMasLongevo.getEdad()) {
                loboMasLongevo = e;
            }
            Lobo l = (Lobo) e;
            if (mejorCazador == null || l.getExitosCaza() > mejorCazador.getExitosCaza()) {
                mejorCazador = l;
            }
        }
    }

    public Reporte calcularReporte(Ecosistema eco) {
        Reporte r = new Reporte();
        r.setTurnoFinal(eco.getTurnoActual());
        r.setColapso(eco.ecosistemaColapsado());
        if (eco.getPlantas().isEmpty()) {
            r.getExtinguidas().add("plantas");
        }
        if (eco.getConejos().isEmpty()) {
            r.getExtinguidas().add("conejos");
        }
        if (eco.getLobos().isEmpty()) {
            r.getExtinguidas().add("lobos");
        }
        r.setActividad(turnoMayorActividad, maxEventos);

        Entidad planta = plantaMasLongeva;
        for (Planta p : eco.getPlantas()) {
            if (planta == null || p.getEdad() > planta.getEdad()) {
                planta = p;
            }
        }
        Entidad conejo = conejoMasLongevo;
        for (Conejo c : eco.getConejos()) {
            if (conejo == null || c.getEdad() > conejo.getEdad()) {
                conejo = c;
            }
        }
        Entidad lobo = loboMasLongevo;
        Lobo cazador = mejorCazador;
        for (Lobo l : eco.getLobos()) {
            if (lobo == null || l.getEdad() > lobo.getEdad()) {
                lobo = l;
            }
            if (cazador == null || l.getExitosCaza() > cazador.getExitosCaza()) {
                cazador = l;
            }
        }
        Entidad[] longevos = {planta, conejo, lobo};
        for (int i = 0; i < longevos.length; i++) {
            if (longevos[i] != null) {
                r.setLongevo(i, longevos[i].getNombre(), longevos[i].getEdad());
            }
        }
        if (cazador != null) {
            r.setCazador(cazador.getNombre(), cazador.getExitosCaza());
        }

        r.setNacimientosMuertes(0, nacimientosPlantas, muertesPlantas);
        r.setNacimientosMuertes(1, nacimientosConejos, muertesConejos);
        r.setNacimientosMuertes(2, 0, muertesLobos);

        calcularMaxMin(r, 0, historialPlantas);
        calcularMaxMin(r, 1, historialConejos);
        calcularMaxMin(r, 2, historialLobos);

        for (int i = 0; i < historialPlantas.size(); i++) {
            r.getHistorial().add(new int[]{i + 1, historialPlantas.get(i),
                historialConejos.get(i), historialLobos.get(i)});
        }
        return r;
    }

    private void calcularMaxMin(Reporte r, int tipo, ArrayList<Integer> historial) {
        if (historial.isEmpty()) {
            return;
        }
        int max = historial.get(0);
        int min = historial.get(0);
        int turnoMax = 1;
        int turnoMin = 1;
        for (int i = 1; i < historial.size(); i++) {
            if (historial.get(i) > max) {
                max = historial.get(i);
                turnoMax = i + 1;
            }
            if (historial.get(i) < min) {
                min = historial.get(i);
                turnoMin = i + 1;
            }
        }
        r.setMaxMin(tipo, max, turnoMax, min, turnoMin);
    }

    public int getNacimientosPlantas() { return nacimientosPlantas; }
    public int getNacimientosConejos() { return nacimientosConejos; }
    public int getMuertesPlantas()     { return muertesPlantas; }
    public int getMuertesConejos()     { return muertesConejos; }
    public int getMuertesLobos()       { return muertesLobos; }
    public int getTurnoMayorActividad() { return turnoMayorActividad; }
    public int getMaxEventos()         { return maxEventos; }
    public Entidad getPlantaMasLongeva() { return plantaMasLongeva; }
    public Entidad getConejoMasLongevo() { return conejoMasLongevo; }
    public Entidad getLoboMasLongevo()   { return loboMasLongevo; }
    public Lobo getMejorCazador()        { return mejorCazador; }
    public ArrayList<Integer> getHistorialPlantas() { return historialPlantas; }
    public ArrayList<Integer> getHistorialConejos() { return historialConejos; }
    public ArrayList<Integer> getHistorialLobos()   { return historialLobos; }

    public void setNacimientos(int plantas, int conejos) {
        nacimientosPlantas = Math.max(0, plantas);
        nacimientosConejos = Math.max(0, conejos);
    }

    public void setMuertes(int plantas, int conejos, int lobos) {
        muertesPlantas = Math.max(0, plantas);
        muertesConejos = Math.max(0, conejos);
        muertesLobos = Math.max(0, lobos);
    }

    public void setActividad(int turnoMayor, int maxEventos) {
        this.turnoMayorActividad = Math.max(0, turnoMayor);
        this.maxEventos = Math.max(0, maxEventos);
    }

    public void setPlantaMasLongeva(Entidad e) { plantaMasLongeva = e; }
    public void setConejoMasLongevo(Entidad e) { conejoMasLongevo = e; }
    public void setLoboMasLongevo(Entidad e)   { loboMasLongevo = e; }
    public void setMejorCazador(Lobo l)        { mejorCazador = l; }
}
