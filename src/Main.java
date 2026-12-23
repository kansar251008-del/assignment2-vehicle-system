public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "petrol");
        Motorcycle bike = new Motorcycle("Honda", 2019, false);
        Truck truck = new Truck("Volvo", 2021, 12.5, 3);
        ElectricCar electricCar = new ElectricCar("BYD", 2024, 4);

        Driver arman = new Driver("Arman", "KZ101");
        car.assignDriver(arman);
        bike.assignDriver("Dana", "KZ102");
        truck.assignDriver("Marat", "KZ103");
        electricCar.assignDriver(arman);

        Vehicle[] vehicles = {car, bike, truck, electricCar};
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriverInfo();
            vehicle.stopEngine();
            System.out.println();
        }
    }
}
