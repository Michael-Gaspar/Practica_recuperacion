package ec.edu.espoch.empresaurbana;

public class Route {
    public String date;
    public String area;
    public float distance;
    public int numberOfPackages;
    public float estimatedTime;
    public Driver driver;
    public Vehicle vehicle;
    
    //constructor
     public Route(String date, String area, float distance, int numberOfPackages, float estimatedTime, Driver driver, Vehicle vehicle) {
        this.date = date;
        this.area = area;
        this.distance = distance;
        this.numberOfPackages = numberOfPackages;
        this.estimatedTime = estimatedTime;
        this.driver = driver;
        this.vehicle = vehicle;
            
        }
        
        public void mostrarInformacion() {
        System.out.println("Fecha: " + date);
        System.out.println("Área: " + area);
        System.out.println("Distancia: " + distance);
        System.out.println("Paquetes: " + numberOfPackages);
        System.out.println("Tiempo estimado: " + estimatedTime);
            
        }
    }
