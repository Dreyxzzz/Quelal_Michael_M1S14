public class App {

    // IA: ordenamiento burbuja usando enlace dinamico con prioridad()
    public static void ordenarPorPrioridad(Producto[] lista) {
        for (int i = 0; i < lista.length - 1; i++) {
            for (int j = 0; j < lista.length - 1 - i; j++) {
                if (lista[j].prioridad() < lista[j + 1].prioridad()) {
                    Producto temp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = temp;
                }
            }
        }
    }

    public static int prioridadConInstanceof(Producto p) {
        if (p instanceof Medicamento) {
            return 5;
        } else if (p instanceof Alimento) {
            return 3;
        } else if (p instanceof ProductoInfantil) {
            return 4;
        }
        return 1;
    }

    public static void main(String[] args) {
        Producto[] inventario = new Producto[8];
        inventario[0] = new Producto("G01", "Cobija", 20);
        inventario[1] = new Alimento("A01", "Arroz", 30, false);
        inventario[2] = new Alimento("A02", "Leche", 12, true);
        inventario[3] = new Medicamento("M01", "Paracetamol", 25, false);
        inventario[4] = new Medicamento("M02", "Insulina", 8, true);
        inventario[5] = new Producto("G02", "Jabon", 15);
        inventario[6] = new Alimento("A03", "Pollo", 10, true);
        inventario[7] = new ProductoInfantil("I01", "Panales", 18, "6-12 meses");

        System.out.println(new Donacion(inventario[0]));
        System.out.println(new Donacion("Supermercados Quito", inventario[1]));

        ordenarPorPrioridad(inventario);
        for (int i = 0; i < inventario.length; i++) {
            System.out.println(inventario[i] + " | Alerta: " + inventario[i].diasAlerta());
        }

        ServicioDespacho servicio = new ServicioDespacho();

        servicio.despachar(inventario[1]);
        servicio.despachar(inventario[3], 5);
        servicio.despachar("Familia Perez", inventario[0], inventario[5]);

        servicio.despachar(inventario[4], 8, "Maria Gomez");
        System.out.println("Limite OK, stock Insulina: " + inventario[4].getCantidad());

        try {
            servicio.despachar(inventario[2], 50);
        } catch (Exception e) {
            System.out.println("Erroneo bloqueado: " + e.getMessage());
        }

        new TrampaConstructor();
    }
}