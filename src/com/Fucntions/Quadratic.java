package com.Fucntions;

import java.util.*;
import java.math.*;

public class Quadratic {
    public static void main(String[] args) {
        double[] ans = qua();
        if (ans == null) {
            System.out.println("No roots are available....");
        }
        else {
            System.out.println(ans[0]);
            System.out.println(ans[1]);
        }
    }

    static double[] qua() {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter three numbers : ");
        double a = in.nextInt();
        double b = in.nextInt();
        double c = in.nextInt();
        double D = ((b * b) - (4 * a * c));


        if (a == 0) {
            System.out.println("Not a quadratic equation...");
            return null;

        }
        else if (D < 0) {
            System.out.println("Not a real roots...");
            return null ;

        } else {
            double x1 = ((-b) + (Math.sqrt(D))) / (2 * a);
            double x2 = ((-b) - (Math.sqrt(D))) / (2 * a);
//            System.out.println(x1);
//            System.out.println(x2);
            double [] arr = { x1, x2 };
            return arr;

        }
    }


}
