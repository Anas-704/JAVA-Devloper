package com.Control_Flow_Statements;

import java.util.Scanner;

public class Largest_Number {

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Enter Numbers : ");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        int max = a;
//        if (b>max) {
//            max = b;
//        }
//        if (c>max) {
//            max =c;
//        }
//        System.out.println(max);

        int large = Math.max(c,Math.max(a,b));
        int small = Math.min(a, Math.min(b,c));
        System.out.println(large  + "\n" + small);

    }
}
