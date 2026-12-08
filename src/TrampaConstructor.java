class PadreTrampa {
    public PadreTrampa() {
        // IA: llamada a metodo sobrescrito dentro del constructor antes de inicializar la subclase
        mostrar();
    }

    public void mostrar() {
        System.out.println("Padre");
    }
}

public class TrampaConstructor extends PadreTrampa {
    private String texto = "Inicializado";

    public TrampaConstructor() {
        super();
    }

    @Override
    public void mostrar() {
        System.out.println("Trampa constructor -> texto es: " + texto);
    }
}