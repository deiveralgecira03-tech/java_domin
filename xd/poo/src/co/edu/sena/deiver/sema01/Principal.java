package co.edu.sena.deiver.sema01;


public class Principal {


    private String codigoServicio;
    private String direccionEntrega;
    private String nombreCliente;
    private double distanciaKm;
    private double tarifaBase;
    private boolean completado;


    private static final double COSTO_POR_KM = 1500.0;



    public Principal(String codigo, String direccion, String cliente, double distancia, double tarifa) {
        this.codigoServicio = codigo;
        this.direccionEntrega = direccion;
        this.nombreCliente = cliente;
        this.distanciaKm = distancia;
        this.tarifaBase = tarifa;
        this.completado = false;
    }

    // Método void (muestra la información detallada del servicio)
    public void mostrarDetalles() {
        System.out.println("=== SERVICIO DE DOMICILIO - Entregas Express ===");
        System.out.println("Código de Servicio: " + codigoServicio);
        System.out.println("Dirección de Entrega: " + direccionEntrega);
        System.out.println("Cliente/Negocio: " + nombreCliente);
        System.out.println(String.format("Distancia Estimada: %.2f km", distanciaKm));
        System.out.println(String.format("Tarifa Base: $%,.2f", tarifaBase));
        System.out.println("Estado: " + (completado ? "COMPLETADO" : "PENDIENTE"));
    }

    /**
     * Método que retorna un valor calculado.
     * Calcula el costo total sumando la tarifa base más el costo por la distancia recorrida.
     * @return El costo total del servicio.
     */
    public double calcularCostoTotal() {
        double costoAdicional = distanciaKm * COSTO_POR_KM;
        return tarifaBase + costoAdicional;
    }


    public String getCodigoServicio() {
        return codigoServicio;
    }

    /**
     * Setter (permite actualizar el estado de la entrega).
     * @param estado Nuevo estado (true = completado, false = pendiente).
     */
    public void setCompletado(boolean estado) {
        this.completado = estado;
    }

    // Ejemplo de un método extra para simular la ejecución del código
    public static void main(String[] args) {
        Principal entrega1 = new Principal(
                "EE-00123",
                "Cra 80 # 40A - 15, Kennedy",
                "Pizzería Napoli",
                4.5,
                6000.0
        );


        entrega1.mostrarDetalles();


        double costoFinal = entrega1.calcularCostoTotal();
        System.out.println(String.format("Costo Total Estimado: $%,.2f", costoFinal));

        System.out.println("\n--- Proceso de Entrega ---\n");


        entrega1.setCompletado(true);


        entrega1.mostrarDetalles();
    }
}