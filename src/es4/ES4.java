package es4;

import java.util.Scanner;

public class ES4 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("inserisci in numero");
        int num = Integer.parseInt(scanner.nextLine());
        for (int i = num; i >= 0 ; i--) {
            System.out.println(i);
        }
    }
}
