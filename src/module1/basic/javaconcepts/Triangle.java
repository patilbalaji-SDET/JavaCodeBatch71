package module1.basic.javaconcepts;

import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Side 1: ");
        double a = sc.nextDouble();

        System.out.print("Enter Side 2: ");
        double b = sc.nextDouble();

        System.out.print("Enter Side 3: ");
        double c = sc.nextDouble();

        double perimeter = a + b + c; 
        double s = perimeter / 2;

        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

        System.out.println("Area = " + area);
        System.out.println("Perimeter = " + perimeter);

        sc.close();
    }
} 
