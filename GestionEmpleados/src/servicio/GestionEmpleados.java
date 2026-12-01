
package servicio;

import modelo.Empleado;
import java.util.ArrayList;
import java.util.List;

public class GestionEmpleados {

    private List<Empleado> empleados = new ArrayList<>();

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    public void mostrarEmpleados() {
        for (Empleado empleado : empleados) 
        {
            empleado.mostrarInformacion();
            System.out.println("-------------------");
        }
    }
}
