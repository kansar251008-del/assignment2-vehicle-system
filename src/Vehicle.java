public abstract class Vehicle {
    protected final String brand;
    private final int year;
    private Driver driver;

    protected Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println(brand + " (" + year + ")");
    }

    // A driver record created here stays with this vehicle.
    void assignDriver(String name, String licenseNumber) {
        driver = new Driver(name, licenseNumber);
    }

    // An existing driver can be shared by several vehicles.
    void assignDriver(Driver driver) {
        this.driver = driver;
    }

    public void displayDriverInfo() {
        if (driver == null) {
            System.out.println("Driver: unassigned");
        } else {
            driver.displayDriverInfo();
        }
    }
}
