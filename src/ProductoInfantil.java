public class ProductoInfantil extends Producto {
    private String edad;

    public ProductoInfantil(String codigo, String nombre, int cantidad, String edad) {
        super(codigo, nombre, cantidad);
        this.edad = edad;
    }

    @Override
    public int diasAlerta() {
        return 10;
    }

    @Override
    public int prioridad() {
        return 4;
    }

    @Override
    public String almacenamiento() {
        return "Area infantil (" + edad + ")";
    }
}