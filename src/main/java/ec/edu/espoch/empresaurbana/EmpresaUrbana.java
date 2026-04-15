package ec.edu.espoch.empresaurbana;

public class EmpresaUrbana {

    public static void main(String[] args) {

        System.out.println("DATOS DEL CONDUCTOR: ");
        Driver driver = new Driver("Michael", "Gaspar", "2200317", "Tipo H", 5);
        driver.mostrarInformacion();

        System.out.println("------------------");

        System.out.println("DATOS DEL VEHUCULO: ");
        Vehicle vehicle = new Vehicle("V01", "Maicol_CR7", "Ferrari", 500, 100, "IN OPERATION");
        vehicle.mostrarInformacion();

        System.out.println("------------------");

        System.out.println("DATOS DE LA RUTA: ");
        Route route = new Route("2026-05-10", "El Coca", 50, 20, 2.5f, driver, vehicle);
        route.mostrarInformacion();

        System.out.println("------------------");
        
        System.out.println("DATOS DE LA APLICACION: ");

        Aplication aplication = new Aplication();
        boolean disponible = aplication.verifyBattery(vehicle, 50);
        System.out.println("Disponible: " + disponible);
    }
}

     
