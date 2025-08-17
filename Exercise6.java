package Lec3_Scanner;

import java.util.Scanner;

public class Exercise6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your full name: ");
        String fullName = sc.nextLine();

        System.out.println("Hello, " + fullName);
    }
}
