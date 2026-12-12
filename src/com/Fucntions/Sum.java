package com.Fucntions;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {

        int ans1 = sum1();
        System.out.println("Answer of the sum is : " + ans1);
        System.out.println(sum1());
        mul();
        greeting();

    }

    static void mul() {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter two numbers : ");
        int a = in.nextInt();
        int b = in.nextInt();

        int result = a * b;
        System.out.println(result);
    }

    static void greeting() {
        System.out.println("Hey Anas How is codingg!! ");
    }

    static int sum1() {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter two numbers : ");
        int x= in.nextInt();
        int y = in.nextInt();
        return x+y;
    }
}