package ec.edu.espoch.empresaurbana;

public class Vehicle {
 
    public String internalCode;
    public String licensePlate;
    public String brand;
    public float maxLoadCapacity;
    public float batteryLevel;
    public String operatingCondition;

    // Constructor
    public Vehicle(String internalCode, String licensePlate, String brand, float maxLoadCapacity, float batteryLevel, String operatingCondition) {
        this.internalCode = internalCode;
        this.licensePlate = licensePlate;
        this.brand = brand;
        this.maxLoadCapacity = maxLoadCapacity;
        this.batteryLevel = batteryLevel;
        this.operatingCondition = operatingCondition;
    }

    public void updateBattery() {
        batteryLevel = batteryLevel;
    }

    public void recargarBateria() {
        batteryLevel = 100;
    }

    public boolean isAvailable() {
        return operatingCondition.equals("IN OPERATION") && batteryLevel > 0;
    }

    public void mostrarInformacion() {
        System.out.println("Código: " + internalCode);
        System.out.println("Placa: " + licensePlate);
        System.out.println("Marca: " + brand);
        System.out.println("Batería: " + batteryLevel);
        System.out.println("Estado: " + operatingCondition);
    }
}
   
