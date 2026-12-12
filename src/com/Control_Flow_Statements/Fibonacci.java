package com.Control_Flow_Statements;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter number num : ");
        int num = in.nextInt();
        int a = 0;
        int b = 1;
        int count = 2;

        while(count<num) {
            int next = a+b;
            System.out.println("Fibonacci Number are : " + next);
            a=b;
            b=next;
            count++;
        }

    }
}
