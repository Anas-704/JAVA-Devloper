package com.Control_Flow_Statements;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int ans=0;
        while (true) {

            System.out.print("Enter Number a : ");
            int a = in.nextInt();
            System.out.print("Enter Number b : ");
            int b = in.nextInt();

            System.out.print("Enter operator : ");
            char op = in.next().charAt(0);

            if (op=='+'){
                ans=a+b;
            }
            else if (op=='-'){
                ans=a-b;
            }
            else if (op=='*'){
                ans=a*b;
            }
            else if (op=='/' && b!=0){
                ans=a/b;
            }
            else if (op=='%' && b!=0){
                ans=a%b;
            }
            else if (op == 'x'||op=='X'){
                break;
            }
            else {
                System.out.println("Invalid Operation !! ");
                continue;
            }
            System.out.println(ans);
        }
    }
}
