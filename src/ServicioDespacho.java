public class ServicioDespacho {

    public void despachar(Producto p) {
        p.despachar(1);
        System.out.println("despachar(Producto): 1 de " + p.getNombre());
    }

    public void despachar(Producto p, int cantidad) {
        p.despachar(cantidad);
        System.out.println("despachar(Producto, int): " + cantidad + " de " + p.getNombre());
    }

    public void despachar(Producto p, int cantidad, String beneficiario) {
        p.despachar(cantidad);
        System.out.println("despachar(Producto, int, String): " + cantidad + " de " + p.getNombre() + " a " + beneficiario);
    }

    // IA: implementacion de parametros variables (varargs) para despachar varios productos juntos
    public void despachar(String beneficiario, Producto... productos) {
        System.out.println("despachar(String, Producto...) para " + beneficiario + ":");
        for (Producto p : productos) {
            p.despachar(1);
            System.out.println(" - 1 de " + p.getNombre());
        }
    }
}