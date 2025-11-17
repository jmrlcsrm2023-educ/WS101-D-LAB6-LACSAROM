package program3;

import java.util.Scanner;

// #3 Write a program that input 5 numbers and stores
// them in an array, then calculates and print their sum and average

public class NumProcessor {
    private int[] numbers = new int[5];
    private int sum = 0;

    public void inputNumbers() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter 5 numbers:");

        for (int i = 0; i < 5; i++) {
            numbers[i] = scanner.nextInt();
            sum += numbers[i];
        }
    }

    public double calculateAverage() {
        return sum / 5.0;
    }

    public void displayResults() {
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + calculateAverage());
    }
}
