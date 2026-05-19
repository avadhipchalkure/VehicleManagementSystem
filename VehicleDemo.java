// Parent class
class Vehicle {

    void start() {
        System.out.println("Vehicle starts");
    }
}

// Child class
class Car extends Vehicle {

    void speed() {
        System.out.println("Car runs at high speed");
    }
}

// Main class
public class VehicleDemo {

    public static void main(String[] args) {

        Car c = new Car();

        c.start();
        c.speed();
    }
}