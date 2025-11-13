package co.edu.sena.deiver.sema01;

public class Secundaria {

    private String idEmpleado;
    private String nombre;
    private String placaMoto;
    private String telefono;
    private int entregasDia;

    public Secundaria(String id, String nombre, String placa, String tel) {
        this.idEmpleado = id;
        this.nombre = nombre;
        this.placaMoto = placa;
        this.telefono = tel;
        this.entregasDia = 0;
    }

    public void mostrarInformacion() {
        System.out.println("=== DOMICILIARIO ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("ID Empleado: " + idEmpleado);
        System.out.println("Placa Moto: " + placaMoto);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Entregas de hoy: " + entregasDia);
    }

    public void registrarEntrega() {
        entregasDia++;
        System.out.println("=> Entrega registrada para " + nombre + ". Total: " + entregasDia);
    }

    public boolean esEficiente() {
        return entregasDia >= 15;
    }

    public String getNombre() {
        return nombre;
    }
}
