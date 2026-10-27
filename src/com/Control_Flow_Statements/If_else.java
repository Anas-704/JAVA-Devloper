package com.Control_Flow_Statements;

import java.util.Scanner;

public class If_else {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter Salary : ");
        float salary = input.nextFloat();

        if (salary > 10000) {
            salary = salary + 2000;
        } else {
            salary +=1000;
        }
        System.out.println(salary);
    }
}
