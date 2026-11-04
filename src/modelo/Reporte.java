package modelo;

import java.util.ArrayList;

public class Reporte {
    public static final String[] TIPOS = {"Planta", "Conejo", "Lobo"};

    private boolean colapso;
    private int turnoFinal;
    private ArrayList<String> extinguidas = new ArrayList<>();

    private int turnoMayorActividad;
    private int eventosMayorActividad;

    private String[] longevoNombre = new String[3];
    private int[] longevoEdad = new int[3];

    private String cazadorNombre;
    private int cazadorExitos;

    private int[] nacimientos = new int[3];
    private int[] muertes = new int[3];

    private int[] maximo = new int[3];
    private int[] turnoMaximo = new int[3];
    private int[] minimo = new int[3];
    private int[] turnoMinimo = new int[3];

    private ArrayList<int[]> historial = new ArrayList<>();

    public boolean isColapso()                 { return colapso; }
    public int getTurnoFinal()                 { return turnoFinal; }
    public ArrayList<String> getExtinguidas()  { return extinguidas; }
    public int getTurnoMayorActividad()        { return turnoMayorActividad; }
    public int getEventosMayorActividad()      { return eventosMayorActividad; }
    public String getLongevoNombre(int tipo)   { return longevoNombre[tipo]; }
    public int getLongevoEdad(int tipo)        { return longevoEdad[tipo]; }
    public String getCazadorNombre()           { return cazadorNombre; }
    public int getCazadorExitos()              { return cazadorExitos; }
    public int getNacimientos(int tipo)        { return nacimientos[tipo]; }
    public int getMuertes(int tipo)            { return muertes[tipo]; }
    public int getMaximo(int tipo)             { return maximo[tipo]; }
    public int getTurnoMaximo(int tipo)        { return turnoMaximo[tipo]; }
    public int getMinimo(int tipo)             { return minimo[tipo]; }
    public int getTurnoMinimo(int tipo)        { return turnoMinimo[tipo]; }
    public ArrayList<int[]> getHistorial()     { return historial; }

    void setColapso(boolean colapso)           { this.colapso = colapso; }
    void setTurnoFinal(int turnoFinal)         { this.turnoFinal = turnoFinal; }
    void setActividad(int turno, int eventos)  { turnoMayorActividad = turno; eventosMayorActividad = eventos; }
    void setLongevo(int tipo, String nombre, int edad) { longevoNombre[tipo] = nombre; longevoEdad[tipo] = edad; }
    void setCazador(String nombre, int exitos) { cazadorNombre = nombre; cazadorExitos = exitos; }
    void setNacimientosMuertes(int tipo, int nac, int mue) { nacimientos[tipo] = nac; muertes[tipo] = mue; }
    void setMaxMin(int tipo, int max, int tMax, int min, int tMin) {
        maximo[tipo] = max; turnoMaximo[tipo] = tMax; minimo[tipo] = min; turnoMinimo[tipo] = tMin;
    }
}
