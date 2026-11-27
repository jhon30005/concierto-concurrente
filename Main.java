public class Main {
    public static void main(String[] args) {
        // Iniciar con 6 entradas
        VentaEntradas venta = new VentaEntradas(6);

        Comprador c1 = new Comprador("Comprador 1", venta);
        Comprador c2 = new Comprador("Comprador 2", venta);
        Comprador c3 = new Comprador("Comprador 3", venta);

        System.out.println("--- INICIO DE LA SIMULACIÓN ---");
        System.out.println("Stock inicial: " + venta.getEntradasDisponibles() + "\n");

        // ==========================================
        // FASE 1: COMPRAS INICIALES
        // ==========================================
        System.out.println(">>> FASE 1: COMPRAS INICIALES <<<");
        
        // Creamos hilos para que simulen concurrencia en la compra
        Thread t1 = new Thread(() -> c1.comprar(3));
        Thread t2 = new Thread(() -> c2.comprar(2));
        Thread t3 = new Thread(() -> c3.comprar(1));

        t1.start(); t2.start(); t3.start();
        try {
            t1.join(); t2.join(); t3.join();
        } catch (InterruptedException e) { e.printStackTrace(); }

        mostrarResultados(venta);

        // ==========================================
        // FASE 2: CANCELACIONES
        // ==========================================
        System.out.println("\n>>> FASE 2: CANCELACIONES <<<");
        
        Thread t4 = new Thread(() -> c1.devolver(2));
        Thread t5 = new Thread(() -> c2.devolver(1));
        // Comprador 3 no devuelve nada

        t4.start(); t5.start();
        try {
            t4.join(); t5.join();
        } catch (InterruptedException e) { e.printStackTrace(); }

        mostrarResultados(venta);

        // ==========================================
        // FASE 3: SEGUNDA COMPRA
        // ==========================================
        System.out.println("\n>>> FASE 3: SEGUNDA COMPRA <<<");
        
        Thread t6 = new Thread(() -> c1.comprar(1));
        Thread t7 = new Thread(() -> c2.comprar(1));
        Thread t8 = new Thread(() -> c3.comprar(1));

        t6.start(); t7.start(); t8.start();
        try {
            t6.join(); t7.join(); t8.join();
        } catch (InterruptedException e) { e.printStackTrace(); }

        // ==========================================
        // RESULTADOS FINALES
        // ==========================================
        System.out.println("\n--- FIN DE LA SIMULACIÓN ---");
        System.out.println("Compras realizadas: " + venta.getEntradasVendidas());
        System.out.println("Entradas canceladas: " + venta.getEntradasCanceladas());
        System.out.println("Entradas vendidas netas: " + venta.getVentasNetas());
        System.out.println("Entradas disponibles: " + venta.getEntradasDisponibles());
        
        System.out.println("\nResumen por comprador:");
        System.out.println("Comprador 1 se queda con: " + c1.getEntradasEnPosesion());
        System.out.println("Comprador 2 se queda con: " + c2.getEntradasEnPosesion());
        System.out.println("Comprador 3 se queda con: " + c3.getEntradasEnPosesion());
    }

    // Método auxiliar para imprimir el stock después de cada fase
    private static void mostrarResultados(VentaEntradas venta) {
        System.out.println("--> Stock disponible actual: " + venta.getEntradasDisponibles());
        System.out.println("--> Ventas netas actuales: " + venta.getVentasNetas());
    }
}