package module1.basic.javaconcepts;

interface Vehiicle {
    void start();
}

class Caar implements Vehiicle {

    public void start() {
        System.out.println("Car Started");
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {

    	Vehiicle v = new Caar();
        v.start();
    }
}