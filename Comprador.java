public class Comprador extends Thread {
    private String nombre;
    private VentaEntradas venta;
    private int comprasExitosas;

    public Comprador(String nombre, VentaEntradas venta) {
        super();
        this.nombre = nombre;
        this.venta = venta;
        this.comprasExitosas = 0;
    }

    @Override
    public void run() {
        while (venta.comprarEntrada()) {
            comprasExitosas++;
            System.out.println(nombre + " compró una entrada");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println(nombre + " finalizó. Compras realizadas: " + comprasExitosas);
    }

    public int getComprasExitosas() {
        return comprasExitosas;
    }
}