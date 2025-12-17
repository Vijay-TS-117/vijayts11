// Abstract class
abstract class Vehicle {

    // Abstract methods
    abstract void calculateSpeed(double distance, double time);
    abstract void calculateVelocity(double displacement, double time);
}

// Subclass Car
class Car extends Vehicle {

    @Override
    void calculateSpeed(double distance, double time) {
        double speed = distance / time;
        System.out.println("Car Speed: " + speed + " km/hr");
    }

    @Override
    void calculateVelocity(double displacement, double time) {
        double velocity = displacement / time;
        System.out.println("Car Velocity: " + velocity + " km/hr");
    }
}

// Subclass Bike
class Bike extends Vehicle {

    @Override
    void calculateSpeed(double distance, double time) {
        double speed = distance / time;
        System.out.println("Bike Speed: " + speed + " km/hr");
    }

    @Override
    void calculateVelocity(double displacement, double time) {
        double velocity = displacement / time;
        System.out.println("Bike Velocity: " + velocity + " km/hr");
    }
}

// Main class
public class AbstractVehicleDemo {
    public static void main(String[] args) {

        Vehicle car = new Car();
        Vehicle bike = new Bike();

        System.out.println("---- Car ----");
        car.calculateSpeed(100, 2);        // distance, time
        car.calculateVelocity(80, 2);

        System.out.println("\n---- Bike ----");
        bike.calculateSpeed(60, 1.5);
        bike.calculateVelocity(50, 1.5);
    }
}ᴛ
