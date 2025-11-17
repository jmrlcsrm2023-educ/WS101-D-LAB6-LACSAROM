package program2;

import java.util.Scanner;

// #2 Write a program to display the Fibonacci series up to N terms

public class Fibonacci {

    public Fibonacci() {
    }

    public void getFibonacciSeries() {
        Scanner scanner = new Scanner(System.in);

        IO.print("Enter a number of terms: ");
        int termsNum = scanner.nextInt();

        int a = 0;
        int b = 1;

        IO.println("fibonacci Series: ");
        for (int i = 1; i <= termsNum; i++) {
            IO.print(a + " ");

            int next = a + b;
            a = b;
            b = next;
        }

    }
}
