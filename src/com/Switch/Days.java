package com.Switch;

import java.util.Scanner;

public class Days {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("Enter Day of Week : ");
        String Days= in.nextLine();

        switch (Days) {

            case "Monday" :
                System.out.println("Monday is the first Day of Week");
                break;

            case "Tuesday" :
                System.out.println("Tuesday Today?");
                break;

            case "Wednesday" :
                System.out.println("its Wednesday ");
                break;

            case "Thursday" :
                System.out.println("Thursday is the fourth Day of Week");
                break;

            case "Friday" :
                System.out.println("Friday is the fivth Day of Week");
                break;

            case "Saturday" :
                System.out.println("Holiday");
                break;

            case "Sunday" :
                System.out.println("Sunday is the day to keep Rest");
                break;

            default:
                System.out.println("Invalid Input....");
        }

    }
}
