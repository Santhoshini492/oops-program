
class Vehicle {

    String brand;
    int speed;

    void start() {
        System.out.println("Vehicle started");
    }

    void stop() {
        System.out.println("Vehicle stopped");
    }
}


class Car extends Vehicle {

    void openTrunk() {
        System.out.println("Car trunk opened");
    }
}


class Bike extends Vehicle {

    void kickStart() {
        System.out.println("Bike kick started");
    }
}

public class VehicleMain {
    public static void main(String[] args) {

        Car car = new Car();
        car.brand = "Toyota";
        car.speed = 120;

        car.start();
        car.openTrunk();
        car.stop();

        System.out.println();

        Bike bike = new Bike();
        bike.brand = "Honda";
        bike.speed = 80;

        bike.start();
        bike.kickStart();
        bike.stop();
    }
}
