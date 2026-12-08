public class Medicamento extends Producto {
    private boolean requiereReceta;

    public Medicamento(String codigo, String nombre, int cantidad, boolean requiereReceta) {
        super(codigo, nombre, cantidad);
        this.requiereReceta = requiereReceta;
    }

    @Override
    public int diasAlerta() {
        return 7;
    }

    @Override
    public int prioridad() {
        return 5;
    }

    @Override
    public String almacenamiento() {
        return requiereReceta ? "Vitrina bajo llave" : "Botiquin";
    }
}