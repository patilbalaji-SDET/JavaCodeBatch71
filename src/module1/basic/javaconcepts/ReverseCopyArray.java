package module1.basic.javaconcepts;

public class ReverseCopyArray {
    public static void main(String[] args) {

        int arr1[] = {10, 20, 30, 40, 50};
        int arr2[] = new int[arr1.length];

        int j = 0;

        for (int i = arr1.length - 1; i >= 0; i--) {
            arr2[j] = arr1[i];
            j++;
        }

        System.out.println("Reverse Copied Array:");

        for (int num : arr2) {
            System.out.println(num);
        }
    }
}