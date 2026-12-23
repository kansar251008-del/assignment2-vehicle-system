public class ElectricCar extends Car {
    public ElectricCar(String brand, int year, int doors) {
        super(brand, year, doors, "electric");
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " electric motor on.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " electric motor off.");
    }
}
