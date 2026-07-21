package module1.basic.javaconcepts;

class Animalll {
    void eat() {
        System.out.println("Animal Eats");
    }
}

class Doggg extends Animal {
    void bark() {
        System.out.println("Dog Barks");
    }
}

class Cat extends Animal {
    void meow() {
        System.out.println("Cat Meows");
    }
}

public class HierarchicalInheritance {
    public static void main(String[] args) {

        Dog d = new Dog();
        Cat c = new Cat();

        d.eat();
        d.bark();

        c.eat();
        c.meow();
    }
}
