package com.Multi_Dimension_Arrays;

import java.util.*;

public class Two_2D_Arrays {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int [][] num  = {
                {1,2,3},
                {4,5},
                {7,8,9,10},
        };

        System.out.println(Arrays.toString(num[0]));
        System.out.println(Arrays.toString(num[1]));
        System.out.println(Arrays.toString(num[2]));


        System.out.println("Enter the size of Array : ");
        int n = in.nextInt();
        int m = in.nextInt();

        int [][] arr = new int [n][m];
        System.out.println("Enter the element in Array : ");
        for(int row = 0; row < arr.length; row ++) {
            for(int col = 0; col <arr[row].length; col++){
                arr[row][col] = in.nextInt();
            }
        }


        for (int i = 0; i<n; i++) {
            System.out.println(Arrays.toString(arr[i]));
        }

       // Enhanced for loop to print arr
        for (int[] a : arr){
            System.out.println(Arrays.toString(a));
        }

    }
}
