package program4;

import java.util.Scanner;

// #4 Write a program to check if an input string is a
// palindrome (reads the same forwards and backward)

public class Palindrome {

    public void enterWord() {
        Scanner scanner = new Scanner(System.in);

        IO.print("Enter a word: ");
        String word = scanner.nextLine();
        String reverse_word = new StringBuilder(word).reverse().toString();

        if (word.equalsIgnoreCase(reverse_word)){
            IO.println(word + " is a palindrome");
        } else {
            IO.println(word + " is not a palindrome");
        }
    }
}
