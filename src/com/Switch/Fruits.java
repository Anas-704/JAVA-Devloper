package com.Switch;

import java.util.Scanner;

public class Fruits {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("Enter name of the Fruits : ");
        String fruits = in.next();

        switch (fruits) {

            case "Apple"  -> System.out.println("Apple is Red ") ;
            case "Mango"  -> System.out.println("Mango is Mast ") ;
            case "Banana" -> System.out.println("Bnana is Yellow ") ;
            case "Chikoo" -> System.out.println("Chikoo is like Aloo! ") ;
        }
    }
}
