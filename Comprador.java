public class Comprador extends Thread {
    private String nombre;
    private VentaEntradas venta;
    
    private int entradasEnPosesion; // Cuántas tiene actualmente
    private int totalAdquiridas;    // Historial (máximo 4)

    public Comprador(String nombre, VentaEntradas venta) {
        this.nombre = nombre;
        this.venta = venta;
        this.entradasEnPosesion = 0;
        this.totalAdquiridas = 0;
    }

    // Ya no usaremos run() para el bucle, pero lo dejamos vacío por herencia
    @Override
    public void run() {
    }

    // Método para comprar una cantidad específica
    public void comprar(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            // Validar que no supere su límite personal de 4
            if (totalAdquiridas >= 4) {
                System.out.println(nombre + " no puede comprar más (límite de 4 alcanzado).");
                break;
            }
            
            if (venta.comprarEntrada()) {
                entradasEnPosesion++;
                totalAdquiridas++;
                System.out.println(nombre + " compró 1 entrada.");
            } else {
                System.out.println(nombre + " no pudo comprar (sin stock).");
                break;
            }
        }
    }

    // Método para devolver entradas
    public void devolver(int cantidad) {
        // Validar que no devuelva más de las que tiene en posesión
        if (cantidad > entradasEnPosesion) {
            System.out.println(nombre + " intentó devolver más de lo que tiene. Operación cancelada.");
            return;
        }
        
        for (int i = 0; i < cantidad; i++) {
            venta.cancelarCompra();
            entradasEnPosesion--;
            System.out.println(nombre + " devolvió 1 entrada.");
        }
    }

    public int getEntradasEnPosesion() {
        return entradasEnPosesion;
    }
}