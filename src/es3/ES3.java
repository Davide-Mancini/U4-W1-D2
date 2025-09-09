package es3;

import java.util.Arrays;
import java.util.Scanner;

public class ES3 {
    public static void main(String[] args) {
        while (true){
            System.out.println("inserisci stringa");
            Scanner scanner = new Scanner(System.in);
            String stringa = scanner.nextLine();
           String[] stringaseparata=  stringa.split("");
           String output = String.join(",", stringaseparata);

            System.out.println(output );
            if (stringa.equals(":q")) break;
    }
}}
