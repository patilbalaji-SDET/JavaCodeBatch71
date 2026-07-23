package module1.basic.javaconcepts;

abstract class Aniimal {

    abstract void sound();

    void eat() {
        System.out.println("Animal Eats");
    }
}

class Doog extends Aniimal {

    void sound() {
        System.out.println("Dog Barks");
    }
}

public class AbstractDemoo {
    public static void main(String[] args) {

    	Doog d = new Doog();

        d.sound();
        d.eat();
    }
}