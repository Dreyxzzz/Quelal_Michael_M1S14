public class Producto {
    protected String codigo;
    protected String nombre;
    protected int cantidad;

    public Producto(String codigo, String nombre, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int diasAlerta() {
        return 30;
    }

    public int prioridad() {
        return 1;
    }

    public String almacenamiento() {
        return "Estanteria general";
    }

    public void despachar(int monto) {
        if (monto <= 0 || monto > cantidad) {
            throw new IllegalArgumentException("Stock insuficiente o monto invalido");
        }
        cantidad -= monto;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " | Stock: " + cantidad + " | Prioridad: " + prioridad() + " | " + almacenamiento();
    }
}