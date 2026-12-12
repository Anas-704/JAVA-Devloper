package com.Arrays;

import java.util.*;


/**

 Given an integer array nums of length n, you want to create an array ans of length 2n
 where ans[i] == nums[i] and ans[i + n] == nums[i] for 0 <= i < n (0-indexed).
 Specifically, ans is the concatenation of two nums arrays.
 Return the array ans.

 Example 1:
 Input: nums = [1,3,2,1]
 Output: [1,3,2,1,1,3,2,1]
 Explanation: The array ans is formed as follows:
 - ans = [nums[0],nums[1],nums[2],nums[3],nums[0],nums[1],nums[2],nums[3]]
 - ans = [1,3,2,1,1,3,2,1]

 Constraints:
 n == nums.length
 1 <= n <= 1000
 1 <= nums[i] <= 1000
 **/

public class Concatanation {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("Enter the size of array : ");
        int n = in.nextInt();

        int[] nums = new int[n];
        int[] ans = new int[2*n];
        System.out.print("Enter elements in  array : ");
        for (int i = 0; i < nums.length; i++) {
            nums[i] = in.nextInt();
        }

        // Method 1 :
        for (int i = 0; i < nums.length; i++) {
            ans[i] = nums[i];
            ans[nums.length+i]=ans[i];
        }
        System.out.println(Arrays.toString(ans));
        System.out.println(n);


        // Method 2 :
        for(int i =0; i<nums.length; i++){
            ans[i] = nums[i];
        }
        for(int i =n; i<ans.length; i++){
            ans[i] = nums[i-nums.length];
        }
        System.out.println(Arrays.toString(ans));


    }
}
