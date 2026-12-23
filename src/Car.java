// Car inherits from Vehicle
public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year); // call the superclass constructor
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car (" + fuelType + ", " + doors + " doors): engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car: engine stopped");
    }
}