package com.Fucntions;

import java.util.Arrays;
import java.util.Scanner;

public class VarArgs {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("ENter two numbers : ");
        int a = in.nextInt();
        int b = in.nextInt();

        System.out.println("Enter Numbers : ");
        String v = in.next();

//        fun(v);
        multiple(a,b,v);

    }

    static void multiple(int a, int b, String... v) {
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Varargs values are : " + Arrays.toString(v));
    }

//    static void fun(String ...v){
//        System.out.println("Numbers are : " + Arrays.toString(v));
//    }
}
