package module1.basic.javaconcepts;

interface A {
    void display();
}

interface B extends A {
    void show();
}

class Demo implements B {

    public void display() {
        System.out.println("Display Method");
    }

    public void show() {
        System.out.println("Show Method");
    }
}

public class InterfaceToInterface {
    public static void main(String[] args) {

        Demo d = new Demo();
        d.display();
        d.show();
    }
}
