package com.Multi_Dimension_Arrays;

import java.util.*;

public class Dynamic_Input_Array {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the size of Array : ");
        int n = in.nextInt();
        int[][] arr = new int[n][];

        System.out.println("Welcome to 2D Array : ");
        for (int row = 0; row < arr.length; row++) {
            System.out.println("Enter the no. of colunms : ");
            int m = in.nextInt();
            arr[row] = new int[m];

            System.out.println("Enter the elements for each row : ");
            for (int col = 0; col < arr[row].length; col++) {
                arr[row][col] = in.nextInt();
            }
        }

        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                System.out.print((arr[row][col] + " "));
            }
            System.out.println(" ");
        }

        // Enhanced for loop
        for(int [] a : arr){
            System.out.println(Arrays.toString(a));
        }
    }
}
