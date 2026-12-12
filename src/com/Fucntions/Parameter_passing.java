package com.Fucntions;

import java.util.Scanner;

public class Parameter_passing {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("Enter your Name : ");
        String naam = in.next();
        String ans = mygreet(naam);
        System.out.println(ans);

        System.out.println("Enter two numbers : ");
        int a = in.nextInt();
        int b = in.nextInt();
        int ans1 = multiply(a,b);
        System.out.println("Multiplication of two numbers is : " + ans1);

    }

    static String mygreet(String name ) {
        String message = "Hello" + " " + name;
        return message;
    }

    static int multiply(int a, int b ) {
        int result = a*b;
        return result;

    }
}
