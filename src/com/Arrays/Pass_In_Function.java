package com.Arrays;

import java.util.*;

public class Pass_In_Function {


    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array : ");
        int n = in.nextInt();

        int [] nums = new int[n];
        for (int i =0; i< nums.length; i++) {
            nums[i] = in.nextInt();
        }
        System.out.println(Arrays.toString(nums));
        change(nums);
        System.out.println(Arrays.toString(nums));
    }
    static void change(int[] arr) {
        arr[2]=99;
    }
}
