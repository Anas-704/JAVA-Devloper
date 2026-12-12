package com.Switch;

import java.util.Scanner;

public class NestedSwitch {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("Enter the Details of Students : ");
        String d = in.next();


            switch (d) {
                case "name":
                    System.out.print("Enter your name : ");
                    String name = in.next();
                    System.out.println("Name of the Student is " + name);
                    break;

                case "email":
                    System.out.println("Enter your email : ");
                    String email = in.next();
                    System.out.println("Email of the Student is " + email);
                    break;

                case "college":
                    System.out.println("M.H Saboo Siddik College of Engineering ");
                    System.out.print("Enter number for department : ");
                    String dept = in.next();
                    switch (dept) {

                        case "1":
                            System.out.println("AIML");
                            break;

                        case "2":
                            System.out.println("IT");
                            break;

                        case "3":
                            System.out.println("EXTC");
                            break;
                    }
                    break;

                case "gender":
                    System.out.println("Your gender is " + "Male");
                    break;

                default:
                    System.out.println("Invalid Input .....");
            }

    }
}
