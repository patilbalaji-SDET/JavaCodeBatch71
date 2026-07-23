package module1.basic.javaconcepts;

class Parentt {
    String name = "Parent";

    void show() {
        System.out.println("Parent Method");
    }
}

class Childd extends Parentt {
    String name = "Child";

    void display() {
        System.out.println(super.name);
        super.show();
    }
}

public class SuperDemo {
    public static void main(String[] args) {
    	Childd c = new Childd();
        c.display();
    }
}
