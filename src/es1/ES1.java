package es1;

import java.util.Scanner;

public class ES1 {
    public static void main(String[] args) {
        System.out.println("Scrivi una parola");
        Scanner scanner =new Scanner(System.in);
       String stringa =  scanner.nextLine();
       stringaPariDispari(stringa);
       //-----------------------------ES 1.2-------------------------
        System.out.println("scrivi un anno");
        int anno = Integer.parseInt(scanner.nextLine());
        annoBisestile(anno);
    }
    public static String stringaPariDispari(String stringa){
   if(stringa.length()%2==0) {
       System.out.println(true);
   }else {
       System.out.println(false);
   }
        return stringa;
    }
    public static int annoBisestile( int anno){
        if(anno%100==0 && anno % 400==0&& anno%4==0){
            System.out.println("anno bisestile1");

        }
        else if(anno%4==0 && anno%100!=0 && anno%400!=0){
            System.out.println("anno bisestile2");
        }

        else{
            System.out.println("anno non bisestile");}
        return anno;
    }
}
