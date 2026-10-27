package com.Anas;

import java.util.Scanner;

public class Temprature {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Temprature in Celcius : ");
        float tempC = in.nextFloat();

        float tempF = (tempC * 9/5) +32;
        System.out.println(tempF);



    }
}
