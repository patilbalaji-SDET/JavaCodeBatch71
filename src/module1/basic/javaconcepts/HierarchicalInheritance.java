package module1.basic.javaconcepts;

class Animalll {
    void eat() {
        System.out.println("Animal Eats");
    }
}

class Doggg extends Animalll {
    void bark() {
        System.out.println("Dog Barks");
    }
}

class Cat extends Animalll {
    void meow() {
        System.out.println("Cat Meows");
    }
}

public class HierarchicalInheritance {
    public static void main(String[] args) {

        Doggg d = new Doggg();
        Cat c = new Cat();

        d.eat();
        d.bark();

        c.eat();
        c.meow();
    }
}
