public class Main {
    public static void main(String[] args) {
        // create vehicles
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 18.5, 3);

        Driver driver1 = new Driver("Alex Smith", "KZ12345");
        Driver driver2 = new Driver("Dana Lee", "KZ67890");

        // driver1 drives two vehicles
        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);

        // one array holds different vehicle types
        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.showDriver();
            System.out.println();
        }
    }
}