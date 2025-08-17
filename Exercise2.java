package Lec3_Scanner;

import java.util.Scanner;

public class Exercise2 {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter name: ");
        String sentence = keyboard.nextLine();

        System.out.print("Enter age: ");
        int s = keyboard.nextInt();
        System.out.print("Hello " + sentence);
        System.out.print(" you are " + s + " year old ");
    }
}
