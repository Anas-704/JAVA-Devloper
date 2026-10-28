package com.Control_Flow_Statements;

import java.util.Scanner;

public class Char {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter any String : ");
        char ch = in.next().trim().charAt(3);
//        here .trim() means it will remove the extra spaces before the string
//        and charAt(3) is it will print character at index 3
        System.out.println(ch);

        String word = "Bro";
        System.out.println(word.charAt(1));

        if (ch >= 'a' && ch <='z') {
            System.out.println("Lowercase");
        }
        else {
            System.out.println("Uppercase");
        }

    }
}
