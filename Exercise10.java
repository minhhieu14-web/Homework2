package Lec3_Scanner;

import java.util.Scanner;

public class Exercise10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        sc.useDelimiter(",|\\s+");

        System.out.print("Enter words separated by ',': ");
        while (sc.hasNext()) {
            System.out.println(sc.next());
        }
    }
}
