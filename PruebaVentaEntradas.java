public class PruebaVentaEntradas {
    public static void main(String[] args) throws InterruptedException {

        // PRUEBA 1: stock cero
        VentaEntradas ventaVacia = new VentaEntradas(0);
        if (ventaVacia.comprarEntrada()) {
            throw new AssertionError("ERROR: se vendió una entrada sin stock");
        }
        System.out.println("PRUEBA 1: OK");

        // PRUEBA 2: stock negativo
        boolean errorDetectado = false;
        try {
            new VentaEntradas(-1);
        } catch (IllegalArgumentException e) {
            errorDetectado = true;
        }
        if (!errorDetectado) {
            throw new AssertionError("ERROR: se permitió un stock negativo");
        }
        System.out.println("PRUEBA 2: OK");

        // PRUEBA 3: concurrencia (20 simulaciones)
        for (int intento = 1; intento <= 20; intento++) {
            VentaEntradas venta = new VentaEntradas(10);
            Comprador[] compradores = new Comprador[15];

            for (int i = 0; i < compradores.length; i++) {
                compradores[i] = new Comprador("Cliente " + (i + 1), venta);
            }

            for (Comprador c : compradores) c.start();
            for (Comprador c : compradores) c.join();

            int totalCompras = 0;
            for (Comprador c : compradores) {
                totalCompras += c.getComprasExitosas();
            }

            if (venta.getEntradasVendidas() != 10
                    || venta.getEntradasDisponibles() != 0
                    || totalCompras != 10) {
                throw new AssertionError("ERROR en simulación " + intento);
            }
        }
        System.out.println("PRUEBA 3: OK");
        System.out.println("\nTODAS LAS PRUEBAS FUERON SUPERADAS");
    }
}