abstract class Vehicle{

    abstract void start();
    abstract void stop();

    void info(){
        System.out.println("This is a vehicle");
    }

}

class Car extends Vehicle{

    void start() {
        System.out.println("Car started.");    
    }

    void stop() {
        System.out.println("Car stopped.");    
    }

}

class Motorcycle extends Vehicle{

    void start() {
        System.out.println("Motorcycle started.");    
    }

    void stop() {
        System.out.println("Motorcycle stopped.");    
    }

    @Override
    void info() {
        System.out.println("This vehicle is motorcycle.");
    }
}


public class abs {
    public static void main(String[] args) {
        
        Car car = new Car();
        Motorcycle motorcycle = new Motorcycle();

        car.start();
        car.stop();
        car.info();

        motorcycle.start();
        motorcycle.stop();
        motorcycle.info();
    }
}