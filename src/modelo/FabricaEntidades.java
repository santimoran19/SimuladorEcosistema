package modelo;

public class FabricaEntidades {
    public static Entidad crear(String tipo, String nombre, double energia, int edad, int datoEspecifico) {
        Entidad e;
        switch (tipo) {
            case "Planta":
                e = new Planta(nombre, energia, datoEspecifico);
                break;
            case "Planta venenosa":
                e = new PlantaVenenosa(nombre, energia, datoEspecifico);
                break;
            case "Conejo":
                e = new Conejo(nombre, energia);
                break;
            case "Lobo":
                Lobo l = new Lobo(nombre, energia);
                l.setExitosCaza(datoEspecifico);
                e = l;
                break;
            default:
                return null;
        }
        e.setEdad(edad);
        return e;
    }
}
