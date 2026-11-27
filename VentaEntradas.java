public class VentaEntradas {
    private int entradasDisponibles;
    private int entradasVendidas;

    public VentaEntradas(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        this.entradasDisponibles = cantidad;
        this.entradasVendidas = 0;
    }

    public synchronized boolean comprarEntrada() {
        if (entradasDisponibles == 0) {
            return false;
        }
        entradasDisponibles--;
        entradasVendidas++;
        return true;
    }

    public synchronized int getEntradasDisponibles() {
        return entradasDisponibles;
    }

    public synchronized int getEntradasVendidas() {
        return entradasVendidas;
    }
}