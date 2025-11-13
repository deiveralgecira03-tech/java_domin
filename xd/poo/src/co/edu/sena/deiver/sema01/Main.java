package co.edu.sena.deiver.sema01;

public class Main {
    private String id;
    private String nombre;
    private String placaMoto;
    private String telefono;
    private int entregasRealizadas;

    public Main(String id, String nombre, String placaMoto, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.placaMoto = placaMoto;
        this.telefono = telefono;
        this.entregasRealizadas = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEntregasRealizadas() {
        return entregasRealizadas;
    }

    public void registrarEntrega() {
        entregasRealizadas++;
        System.out.println(nombre + " ha registrado una entrega. Total: " + entregasRealizadas);
    }

    public boolean esEficiente() {
        return entregasRealizadas >= 15;
    }

    public void mostrarInformacion() {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Placa de moto: " + placaMoto);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Entregas realizadas: " + entregasRealizadas);
    }
}