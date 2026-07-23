package module1.basic.javaconcepts;

abstract class Employee {

    abstract void work();

    void salary() {
        System.out.println("Salary Credited");
    }
}

class Developer extends Employee {

    void work() {
        System.out.println("Coding");
    }
}

public class AbstractClassDemo {
    public static void main(String[] args) {
        Developer d = new Developer();
        d.work();
        d.salary();
    }
}
