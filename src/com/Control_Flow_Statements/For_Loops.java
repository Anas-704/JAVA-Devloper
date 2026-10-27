package com.Control_Flow_Statements;

import java.util.Scanner;

public class For_Loops {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number n : ");
        int n = input.nextInt();

        for(int i = 1; i<n; i++) {
            int num = (i+1)/2;
            System.out.println(num);

        }
    }
}
