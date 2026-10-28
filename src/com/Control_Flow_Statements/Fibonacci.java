package com.Control_Flow_Statements;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter number n : ");
        int num = in.nextInt();
        int a = 0;
        int b = 1;
        int next = a + b;

        for (int i  = 1 ; i<=num; i++) {
            next = next + b;
            b=next;
            System.out.println(next);

        }
    }
}
