package com.Anas;

public class BasicsOfLoops {
    public static void main(String[] args) {
        System.out.println("Welcom to Basic Of loops !! ");

        if(true) {
            System.out.println("It is explicity True so it will run ");
        }
        if (false) {
            System.out.println("It will not print");
        }

        int count =1;
        while (count!=6) {
            System.out.println(count);
            count++;
        }

        for (int i = 1; i!=6; i++){
            System.out.println("i = " + i);
        }


    }
}
