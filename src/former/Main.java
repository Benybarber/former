/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package former;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author benba02
 */
public class Main {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Form> formlista = new ArrayList<>();
        System.out.println("Vilken form vill du skapa?(0-4)");
        System.out.println("1. Skriv ut listan");
        System.out.println("2. Cirkel");
        System.out.println("3. Rektangel");
        System.out.println("4. Triangel");
        System.out.println("0. Avsluta");
        int val = input.nextInt();
        
        switch (val){
            case 1:
                for(Form a: formlista){
                    
                }
            
            case 2:
                    System.out.println("Skriv x-kordinaten:"); 
                    int x = input.nextInt();
                    System.out.println("Skriv y kordinaten:"); 
                    int y = input.nextInt();
                    System.out.println("Skriv basen:"); 
                    int bas = input.nextInt();
                    System.out.println("Skriv höjden:"); 
                    int höjd = input.nextInt();
    }
    }

}
