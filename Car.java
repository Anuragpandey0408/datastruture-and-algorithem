// Parent class
class Vehicle {
    int wheelsCount;
    String model;

    void start() {
        System.out.println("Vehicle is starting");
    }
}

// Child class
public class Car extends Vehicle {
    public static void main(String[] args) {
        Car obj = new Car();
        obj.wheelsCount = 4;
        obj.model = "Sedan";
        obj.start();
        System.out.println("Car Model : " + obj.model);
    }
}