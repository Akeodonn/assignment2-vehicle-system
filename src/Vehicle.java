// Abstract superclass for all vehicles
public abstract class Vehicle {
    // protected: visible to subclasses
    protected String brand;
    protected int year;
    // private: accessible only through methods
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    // default access (no modifier): visible inside the same package
    void showDriver() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned");
        }
    }
}