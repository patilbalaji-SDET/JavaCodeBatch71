package module1.basic.javaconcepts;

import java.util.Scanner;

public class MathOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); 

        System.out.print("Enter First Number: ");
        int a = sc.nextInt();

        System.out.print("Enter Second Number: ");
        int b = sc.nextInt();

        System.out.println("Square Root of a = " + Math.sqrt(a));
        System.out.println("Maximum = " + Math.max(a, b));
        System.out.println("Minimum = " + Math.min(a, b));
        System.out.println("Multiplication = " + (a * b));
        System.out.println("Addition = " + (a + b));
        System.out.println("Subtraction = " + (a - b));
        System.out.println("Absolute Value of a = " + Math.abs(a));

        sc.close();
    }
}
  