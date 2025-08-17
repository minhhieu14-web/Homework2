package Lec3_Scanner;

import java.util.Scanner;

public class Exercise7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        System.out.println("You entered: " + sentence);
    }
}
