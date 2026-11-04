package modelo;

public interface Mortal {
    boolean estaVivo();

    void morir();

    double getEnergia();

    String getNombre();

    default boolean verificarMuerte() {
        if (getEnergia() <= 0) {
            morir();
            return true;
        }
        return false;
    }
}
