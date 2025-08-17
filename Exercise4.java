package Lec3_Scanner;

import java.util.Scanner;

public class Exercise4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two floats separated by space: ");
        float num1 = sc.nextFloat();
        float num2 = sc.nextFloat();

        float average = (num1 + num2) / 2;
        System.out.println("The average is: " + average);

    }
}
