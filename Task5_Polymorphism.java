// Task 5: Polymorphism - Method Overloading and Overriding

// Part A: Method Overloading
class Calculator {

    // Method with 2 integer parameters
    int calculate(int a, int b) {
        return a + b;
    }

    // Method with 2 double parameters
    double calculate(double a, double b) {
        return a + b;
    }

    // Method with 3 integer parameters
    int calculate(int a, int b, int c) {
        return a + b + c;
    }
}

// Part B: Method Overriding
class Vehicle {

    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car starts with a key");
    }
}

class Bike extends Vehicle {

    @Override
    void start() {
        System.out.println("Bike starts with a self-start button");
    }
}

// Main class
public class PolymorphismDemo {

    public static void main(String[] args) {

        // Method Overloading
        Calculator obj = new Calculator();

        System.out.println("Method Overloading:");
        System.out.println("calculate(10, 20) = " + obj.calculate(10, 20));
        System.out.println("calculate(10.5, 20.5) = " + obj.calculate(10.5, 20.5));
        System.out.println("calculate(10, 20, 30) = " + obj.calculate(10, 20, 30));

        // Method Overriding
        System.out.println("\nMethod Overriding:");

        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        v1.start();
        v2.start();
    }
}