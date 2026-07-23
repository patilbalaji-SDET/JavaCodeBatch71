package module1.basic.javaconcepts;

interface Employees {
    void work();
}

class Developers implements Employees {

    public void work() {
        System.out.println("Coding");
    }
}

public class InterfaceAbstraction {
    public static void main(String[] args) {

        Employees e = new Developers();
        e.work();
    }
}
