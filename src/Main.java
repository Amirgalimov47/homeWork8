import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        //Task1
        System.out.println("Задание 1");
        int[] inputArray1 = {1200, 1500, 1000, 1800, 1300};
        int sum = 0;
        int max = inputArray1[0];
        int min = inputArray1[0];
        for (int value : inputArray1) {
            sum += value;
            if (value > max) {
                max = value;
            }
            if (value > min) {
                min = value;
            }
        }
        double average = (double) sum / inputArray1.length;
        double[] outputArray1 = {sum, max, min, average};
        System.out.println("inputArray1: " + Arrays.toString(inputArray1));
        System.out.println("outputArray1: " + Arrays.toString(outputArray1));

        //Task2
        System.out.println("Задание 2");
        int[] inputArray2 = {5000, 6000, 5500, 7000, 6500};
        double[] outputArray2 = new double[inputArray2.length];
        double tax = 0.13;
        for (int i = 0; i < inputArray2.length; i++) {
            outputArray2[i] = inputArray2[i] * tax;
        }
        System.out.println("inputArray2: " + Arrays.toString(inputArray2));
        System.out.println("outputArray2: " + Arrays.toString(outputArray2));

        //Task3
        System.out.println("Задание 3");
        int[] inputArray3 = {3000, 6000, 8000, 4500, 5200};
        boolean[] outputArray3 = new boolean[inputArray3.length];
        int maxBonus = 5000;
        for (int i = 0; i < inputArray3.length; i++) {
            outputArray3[i] = inputArray3[i] > maxBonus;
        }
        System.out.println("inputArray3: " + Arrays.toString(inputArray3));
        System.out.println("outputArray3: " + Arrays.toString(outputArray3));

        //Task4
        System.out.println("Задание 4");
        int[] inputArray4 = {1500, 1200, 800, -400, 100};
        boolean[] outputArray4 = {true};
        for (int value : inputArray4) {
            if (value < 0) {
                outputArray4[0] = false;
                break;
            }
        }
        System.out.println("inputArray4: " + Arrays.toString(inputArray4));
        System.out.println("outputArray4: " + Arrays.toString(outputArray4));

        //Task5
        System.out.println("Задание 5");
        int[] inputArray5 = {20000, -5000, 15000, 0, 10000};
        int[] outputArray5 = {0};
        for (int value : inputArray5) {
            if (value > 0) {
                outputArray5[0]++;
            }
        }
        System.out.println("inputArray5: " + Arrays.toString(inputArray5));
        System.out.println("outputArray5: " + Arrays.toString(outputArray5));
    }
}