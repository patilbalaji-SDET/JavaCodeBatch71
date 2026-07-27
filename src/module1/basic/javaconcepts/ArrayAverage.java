package module1.basic.javaconcepts;

public class ArrayAverage {
    public static void main(String[] args) {

        int arr[] = {45, 67, 89, 90, 78};

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        double avg = (double) sum / arr.length;

        System.out.println("Average = " + avg);
    }
}