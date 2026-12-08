import java.time.LocalDate;

public class Donacion {
    private String donante;
    private Producto producto;
    private LocalDate fecha;

    public Donacion(String donante, Producto producto) {
        this(donante, producto, LocalDate.now());
    }

    public Donacion(Producto producto) {
        this("Anonimo", producto, LocalDate.now());
    }

    public Donacion(String donante, Producto producto, LocalDate fecha) {
        this.donante = donante;
        this.producto = producto;
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return donante + " dono " + producto.getNombre() + " el " + fecha;
    }
}
