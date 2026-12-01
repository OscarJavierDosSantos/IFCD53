
package principal;

import modelo.Directivo;
import modelo.Ingeniero;
import modelo.EmpleadoGeneral;
import servicio.GestionEmpleados;

public class Main {

    public static void main(String[] args) {

        GestionEmpleados gestion = new GestionEmpleados();

        Directivo directivo = new Directivo("Carlos", 3000, 1000);
        Ingeniero ingeniero = new Ingeniero("Laura", 2500, 500);
        EmpleadoGeneral empleado = new EmpleadoGeneral("Oscar", 2500,0);

        gestion.agregarEmpleado(directivo);
        gestion.agregarEmpleado(ingeniero);
        gestion.agregarEmpleado(empleado);

        gestion.mostrarEmpleados();
    }
}
