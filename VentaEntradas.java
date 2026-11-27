public class VentaEntradas {
    private int entradasDisponibles;
    private int entradasVendidas;
    private int entradasCanceladas; // Nuevo contador

    public VentaEntradas(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        this.entradasDisponibles = cantidad;
        this.entradasVendidas = 0;
        this.entradasCanceladas = 0;
    }

    public synchronized boolean comprarEntrada() {
        if (entradasDisponibles == 0) {
            return false;
        }
        entradasDisponibles--;
        entradasVendidas++;
        return true;
    }

    // NUEVO MÉTODO: Para devolver entradas
    public synchronized void cancelarCompra() {
        entradasDisponibles++;
        entradasCanceladas++;
    }

    public synchronized int getEntradasDisponibles() {
        return entradasDisponibles;
    }

    public synchronized int getEntradasVendidas() {
        return entradasVendidas;
    }

    public synchronized int getEntradasCanceladas() {
        return entradasCanceladas;
    }
    
    // Método para ventas netas (Vendidas - Canceladas)
    public synchronized int getVentasNetas() {
        return entradasVendidas - entradasCanceladas;
    }
}