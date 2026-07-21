package module1.basic.javaconcepts;

import java.util.Scanner;

public class Square {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Side: ");
        double side = sc.nextDouble();

        double area = side * side;
        double perimeter = 4 * side;

        System.out.println("Area = " + area);
        System.out.println("Perimeter = " + perimeter);

        sc.close();
    }
}
