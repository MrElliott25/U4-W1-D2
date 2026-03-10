package Esercizio3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        boolean myFlag = true;
        while(myFlag){
            System.out.println("Inserire una stringa da stampare carattere per carattere");
            System.out.println("INSERIRE :q PER USCIRE!");
            String myInput = scanner.nextLine();
            if(myInput.equals(":q")) break;
            else{
                String[] splittedString = myInput.split("");
                for(String singleChar : splittedString){
                    System.out.println(singleChar+", ");
                }
            }
        }
    }
}
