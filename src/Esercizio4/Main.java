package Esercizio4;

import java.util.Scanner;

import static java.lang.Integer.parseInt;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserire un numero per il conto alla rovescia!");
        int countdown = parseInt(scanner.nextLine());
        System.out.println("Secondi al lancio: " + countdown);
        for(int i = countdown; i>0; i--){
            if(i%2==0) System.out.println("[OK] " + i);
            else System.out.println("[CHECK] " + i);
            if(i==10) System.out.println("---------SEPARAZIONE STADIO--------");
        }
        System.out.println("---------🚀 IGNITION -----------");
    }
}
