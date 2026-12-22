public class Main {

    public static void main(String[] args) {
        Car car = new Car("Toyota Camry", 2020, 4, "Petrol");
        ElectricCar tesla = new ElectricCar("Tesla Model 3", 2023, 4, 75);
        Motorcycle moto = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo FH", 2018, 20.5, 3);

        Driver d1 = new Driver("Yerlan", "KZ-102345");
        Driver d2 = new Driver("Arman", "KZ-205678");

        car.setDriver(d1);
        tesla.setDriver(d1);
        moto.setDriver(d2);

        Vehicle[] vehicles = {car, tesla, moto, truck};

        for (Vehicle v : vehicles) {
            System.out.println("----------------------------");
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
        }

        System.out.println("\n===== Drivers =====");
        for (Vehicle v : vehicles) {
            System.out.print(v.getBrand() + " -> ");
            v.displayDriver();
        }
    }
}
