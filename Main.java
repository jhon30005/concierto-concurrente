public class Main {
    public static void main(String[] args) {
        VentaEntradas venta = new VentaEntradas(10);

        Comprador comprador1 = new Comprador("Comprador 1", venta);
        Comprador comprador2 = new Comprador("Comprador 2", venta);
        Comprador comprador3 = new Comprador("Comprador 3", venta);

        System.out.println("INICIO DE VENTA DE ENTRADAS");

        comprador1.start();
        comprador2.start();
        comprador3.start();

        try {
            comprador1.join();
            comprador2.join();
            comprador3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Proceso interrumpido");
            return;
        }

        int totalCompras = comprador1.getComprasExitosas()
                + comprador2.getComprasExitosas()
                + comprador3.getComprasExitosas();

        System.out.println("\nVENTA FINALIZADA");
        System.out.println("Entradas vendidas: " + venta.getEntradasVendidas());
        System.out.println("Entradas disponibles: " + venta.getEntradasDisponibles());
        System.out.println("Total registrado por compradores: " + totalCompras);
    }
}