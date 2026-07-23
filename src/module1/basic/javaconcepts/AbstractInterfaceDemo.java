package module1.basic.javaconcepts;

interface Vehicles {
    void start();
}

abstract class Cars implements Vehicles {

    void fuel() {
        System.out.println("Petrol Required");
    }
}

class BMW extends Cars {

    public void start() {
        System.out.println("BMW Started");
    }
}

public class AbstractInterfaceDemo {
    public static void main(String[] args) {

        BMW b = new BMW();
        b.start();
        b.fuel();
    }
}
