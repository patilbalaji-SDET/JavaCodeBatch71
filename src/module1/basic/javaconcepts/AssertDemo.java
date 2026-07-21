package module1.basic.javaconcepts;

public class AssertDemo {
    public static void main(String[] args) {

        int age = 20;

        assert age >= 18 : "Age should be 18 or above";

        System.out.println("Eligible");
    }
}
