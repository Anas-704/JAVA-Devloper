package com.Arrays;

import java.util.*;

public class Array {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array : ");
        int n = in.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter elements in  array : " );
        for(int i = 0; i<arr.length; i++){
            arr[i] = in.nextInt();
        }
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }

        System.out.println("");

        for (int num : arr){ //  this means for every element in array , here num represent all element in arr
            System.out.print(num + " ");
        }
        System.out.println("  ");

        int sum=0;
        for(int i =0; i<arr.length-1; i++ ){
             sum =sum +arr[i];
        }
        System.out.println(sum);

        String[] str = new String[n];
        for(int i =0; i< str.length; i++) {
            str[i] = in.nextLine();
        }
        System.out.println(Arrays.toString(str));

        str[2] = "kid";
        System.out.println(Arrays.toString(str));
    }
}
