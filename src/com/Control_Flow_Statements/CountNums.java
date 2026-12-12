package com.Control_Flow_Statements;

import java.util.Scanner;

public class CountNums {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Number n : ");
        int n = in.nextInt();

        int count = 0;
        while(n>0) {
            if (n % 10 == 3) {
                count++;
            }
            n = n / 10;
        }
        System.out.println(count);
    }
}
