
interface Electric {
    void chargeBattery();
}

abstract class Vehicle {

    String brand;
    String model;

    Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    abstract void start();

    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
    }
}

class Car extends Vehicle {

    Car(String brand, String model) {
        super(brand, model);
    }

 
    void start() {
        System.out.println("Car starts with a key.");
    }
}

class Bike extends Vehicle {

    Bike(String brand, String model) {
        super(brand, model);
    }

   
    void start() {
        System.out.println("Bike starts with a self-start button.");
    }
}

class ElectricCar extends Vehicle implements Electric {

    ElectricCar(String brand, String model) {
        super(brand, model);
    }

    void start() {
        System.out.println("Electric car starts silently.");
    }

    public void chargeBattery() {
        System.out.println("Electric car battery is charging.");
    }
}

public class VehicleHierarchy {

    public static void main(String[] args) {

        Car car = new Car("Toyota", "Fortuner");
        Bike bike = new Bike("Yamaha", "R15");
        ElectricCar electricCar = new ElectricCar("Tesla", "Model 3");

        System.out.println("Car Details");
        car.displayInfo();
        car.start();

        System.out.println("Bike Details");
        bike.displayInfo();
        bike.start();

        System.out.println("Electric Car Details");
        electricCar.displayInfo();
        electricCar.start();
        electricCar.chargeBattery();
    }
}