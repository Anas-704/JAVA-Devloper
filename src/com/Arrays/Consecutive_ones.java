package com.Arrays;


/**

 Q3. Max Consecutive Ones:
 Given a binary array nums, return the maximum number of consecutive 1's in the array.

 Example 1:
 Input: nums = [1,1,0,1,1,1]
 Output: 3
 Explanation: The first two digits or the last three digits are consecutive 1s.
 The maximum number of consecutive 1s is 3

 **/

import java.util.Scanner;

public class Consecutive_ones {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter size of array : ");
        int n = in.nextInt();

        int [] nums = new int[n];
        System.out.println("Enter the elements of array : ");
        for (int i=0; i<nums.length; i++){
            int input = in.nextInt();
            if(input==0 || input==1){
                nums[i]=input;
            }
            else{
                System.out.println("Enter valid input!!");
                i--;
            }
        }

        int maxCount=0;
        int count = 0;
        for (int i =0; i<nums.length; i++) {
            if(nums[i]==1){
                count++;
            }
            else{
                count=0;
            }
            maxCount= Math.max(count, maxCount);
        }
        //input =[1,1,0,1,0,0,1,1,1,0]
        System.out.println(maxCount);


    }
}
