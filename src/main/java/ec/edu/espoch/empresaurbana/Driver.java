package ec.edu.espoch.empresaurbana;

public class Driver {
    
    public String firstName;
    public String lastName;
    public String id;
    public String licenseNumber;
    public int yearsOfExperience;

    // Constructor
    public Driver(String firstName, String lastName, String id, String licenseNumber, int yearsOfExperience) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        this.licenseNumber = licenseNumber;
        this.yearsOfExperience = yearsOfExperience;
    }

    public boolean tieneLicenciaValida() {
        return licenseNumber != null && !licenseNumber.isEmpty();
    }

    public void mostrarInformacion() {
        System.out.println("Driver: " + firstName + " " + lastName);
        System.out.println("ID: " + id);
        System.out.println("Licencia: " + licenseNumber);
        System.out.println("Experiencia: " + yearsOfExperience + " años");
    }
}
