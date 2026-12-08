public class Alimento extends Producto {
    private boolean refrigerado;

    public Alimento(String codigo, String nombre, int cantidad, boolean refrigerado) {
        super(codigo, nombre, cantidad);
        this.refrigerado = refrigerado;
    }

    @Override
    public int diasAlerta() {
        return refrigerado ? 5 : 15;
    }

    @Override
    public int prioridad() {
        return refrigerado ? 4 : 3;
    }

    @Override
    public String almacenamiento() {
        return refrigerado ? "Camara fria" : "Bodega ventilada";
    }
}