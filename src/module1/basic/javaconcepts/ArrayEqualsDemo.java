package module1.basic.javaconcepts;

import java.util.Arrays;

public class ArrayEqualsDemo {
    public static void main(String[] args) {

        int arr1[] = {10, 20, 30, 40};
        int arr2[] = {10, 20, 30, 40};

        if (Arrays.equals(arr1, arr2)) {
            System.out.println("Arrays are Equal");
        } else {
            System.out.println("Arrays are Not Equal");
        }
    }
}
