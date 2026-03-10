package Esercizio1;

import java.util.Scanner;

import static java.lang.Integer.parseInt;

public class Main {
    public static void main(String[] args){
        System.out.println("Inserire una stringa per il metodo stringaPariDispari");
        Scanner scanner = new Scanner(System.in);
        System.out.println(stringaPariDispari(scanner.nextLine()));
        System.out.println("Inserire un numero per il metodo annoBisestile");
        System.out.println(annoBisestile(parseInt(scanner.nextLine())));
    }

    static boolean stringaPariDispari(String stringa){
        return stringa.length() % 2 == 0;
    }
    static boolean annoBisestile(int anno){
        if(anno%4==0){
            if(anno%100==0){
                return anno % 400 == 0;
            }
            else return true;
        }
        return false;
    }
}
