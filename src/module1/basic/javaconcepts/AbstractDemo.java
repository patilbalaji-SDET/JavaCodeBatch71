package module1.basic.javaconcepts;

abstract class Vehicle {

    // Abstract Method
    abstract void start();

    // Concrete Method
    void stop() {
        System.out.println("Vehicle Stopped");
    }
}

class Car extends Vehicle {

    // Implementation of Abstract Method
    void start() {
        System.out.println("Car Started");
    }
}

public class AbstractDemo {
    public static void main(String[] args) {

        Car c = new Car();

        c.start();
        c.stop();
    }
}
