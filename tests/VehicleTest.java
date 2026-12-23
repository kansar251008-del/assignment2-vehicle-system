import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class VehicleTest {
    private static void checkOutput(Runnable action, String... lines) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream console = System.out;
        try (PrintStream capture = new PrintStream(buffer)) {
            System.setOut(capture);
            action.run();
        } finally {
            System.setOut(console);
        }

        String expected = String.join(System.lineSeparator(), lines);
        if (!expected.equals(buffer.toString().trim())) {
            throw new AssertionError("Expected: " + expected + "\nGot: " + buffer);
        }
    }

    private static void checkVehicle(Vehicle vehicle, String... lines) {
        checkOutput(() -> {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        }, lines);
    }

    public static void main(String[] args) {
        Car car = new Car("Kia", 2018, 2, "diesel");
        Truck truck = new Truck("MAN", 2022, 8.0, 2);
        checkVehicle(car, "Kia car engine started.", "Kia (2018)",
                "2 doors, diesel", "Kia car engine stopped.");
        checkVehicle(new Motorcycle("Ural", 2016, true),
                "Ural motorcycle engine started.", "Ural (2016)",
                "Sidecar: yes", "Ural motorcycle engine stopped.");
        checkVehicle(truck, "MAN truck engine started.", "MAN (2022)",
                "Capacity: 8.0 t, axles: 2", "MAN truck engine stopped.");
        checkVehicle(new ElectricCar("Nissan", 2023, 5),
                "Nissan electric motor on.", "Nissan (2023)",
                "5 doors, electric", "Nissan electric motor off.");

        checkOutput(car::displayDriverInfo, "Driver: unassigned");
        Driver driver = new Driver("Ali", "KZ200");
        car.assignDriver(driver);
        truck.assignDriver(driver);
        checkOutput(car::displayDriverInfo, "Driver: Ali (KZ200)");
        checkOutput(truck::displayDriverInfo, "Driver: Ali (KZ200)");
        truck.assignDriver("Aida", "KZ201");
        checkOutput(truck::displayDriverInfo, "Driver: Aida (KZ201)");
        checkOutput(car::displayDriverInfo, "Driver: Ali (KZ200)");
        car.assignDriver(null);
        checkOutput(car::displayDriverInfo, "Driver: unassigned");
        System.out.println("All vehicle tests passed.");
    }
}
