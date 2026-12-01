package modelo;

import interfaces.Calculable;

public abstract class Empleado implements Calculable {

    private String nombre;
    private double sueldo;
    private double incentivo;

    public Empleado(String nombre, double sueldo,double bono) {
        this.nombre = nombre;
        this.sueldo = sueldo;
        this.incentivo = bono;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSueldo() {
        return sueldo;
    }
    public double getIncentivo() {
        return incentivo;
    }

    public abstract String getCargo();

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Cargo: " + getCargo());
        System.out.println("Sueldo: " + getSueldo() + " euros");
        System.out.println("Bono: " + getIncentivo() + " euros");
        System.out.println("Sueldo + Bono: " + calcularSueldo() + " euros");
    }
}
