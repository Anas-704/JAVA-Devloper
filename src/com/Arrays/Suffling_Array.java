package com.Arrays;


import java.util.*;

/**
 Q2. Shuffle the Array
 Given the array nums consisting of 2n elements in the form [x1,x2,...,xn,y1,y2,...,yn].
 Return the array in the form [x1,y1,x2,y2,...,xn,yn].

 Example 1:
 Input: nums = [2,5,1,3,4,7], n = 3
 Output: [2,3,5,4,1,7]
 Explanation: Since x1=2, x2=5, x3=1, y1=3, y2=4, y3=7 then the answer is [2,3,5,4,1,7].

 Constraints:
 1 <= n <= 500
 nums.length == 2n
 1 <= nums[i] <= 10^3
 */

public class Suffling_Array {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("Enter the size of Array : ");
        int n = in.nextInt();

        int[] nums = new int[2*n];
        System.out.println("Enter element in array : ");
        for(int i=0; i<2*n; i++){
            nums[i] = in.nextInt();
        }

        int[] num1 = new int[2*n];

        for(int i = 0; i< nums.length/2; i++){
            num1[2*i] = nums[i];
            num1[2*i+1] = nums[n+i];
        }
            System.out.println(Arrays.toString(num1));

        // Anther advance method
        int m = 1001;
        for(int i = 0; i < n; i++){
            nums[2*i] += (nums[i] % m) * m;
            nums[2*i+1] += (nums[n+i] % m) * m;
        }

        for(int i = 0; i < 2*n; i++){
            nums[i] = nums[i] / m;
        }

        System.out.println(Arrays.toString(nums));

    }

}
