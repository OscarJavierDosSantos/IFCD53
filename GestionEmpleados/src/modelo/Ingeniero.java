
package modelo;

public class Ingeniero extends Empleado {

    private double incentivo;

    public Ingeniero(String nombre, double sueldo, double bono) {
        super(nombre, sueldo,bono);
        this.incentivo = bono;
    }

    @Override
    public double calcularSueldo() {
        return getSueldo() + incentivo;
    }
    @Override
    public String getCargo() {
        return "Ingeniero";
    }
}
