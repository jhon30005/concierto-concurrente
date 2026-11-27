public class PruebaVentaEntradas {
    public static void main(String[] args) {
        System.out.println("Iniciando pruebas del nuevo sistema...");

        // PRUEBA 1: Validar que no se permiten stock negativos en el constructor
        boolean errorDetectado = false;
        try {
            new VentaEntradas(-1);
        } catch (IllegalArgumentException e) {
            errorDetectado = true;
        }
        if (!errorDetectado) {
            throw new AssertionError("ERROR: se permitió un stock negativo");
        }
        System.out.println("PRUEBA 1: OK (Validación de stock negativo)");

        // PRUEBA 2: Comprobar que la cancelación devuelve la entrada al stock
        VentaEntradas venta = new VentaEntradas(2);
        venta.comprarEntrada(); // Queda 1
        venta.comprarEntrada(); // Queda 0
        
        if (venta.getEntradasDisponibles() != 0) {
            throw new AssertionError("ERROR: el stock debería ser 0");
        }

        venta.cancelarCompra(); // Debería volver a 1
        
        if (venta.getEntradasDisponibles() != 1) {
            throw new AssertionError("ERROR: la cancelación no devolvió la entrada al stock");
        }
        System.out.println("PRUEBA 2: OK (Cancelación devuelve stock)");

        System.out.println("\nTODAS LAS PRUEBAS FUERON SUPERADAS");
    }
}