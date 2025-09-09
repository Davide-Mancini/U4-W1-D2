package es2;

import java.util.Scanner;

public class ES2 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("scrivi un numero");
        int num = Integer.parseInt(scanner.nextLine());
        switch (num){
            case 0:{
                System.out.println("zero");
                break;
            }
            case 1:{
                System.out.println("uno");
                break;
            }
            case 2:{
                System.out.println("due");
                break;
            }
            case 3:{
                System.out.println("tre");
                break;
            }
            default:
                System.out.println("ERRORE!");
        }
    }

}
