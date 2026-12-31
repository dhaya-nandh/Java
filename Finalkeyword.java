final class Bike { // cannot be inherited
    final int speed = 60; // cannot change value

    final void run() { // cannot override
        System.out.println("Running at " + speed + " km/h");
    }
}

public class FinalDemo {
    public static void main(String[] args) {
        Bike b = new Bike();
        b.run();
        // b.speed = 100; // Error
    }
}