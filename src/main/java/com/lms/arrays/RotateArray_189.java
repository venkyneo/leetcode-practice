package com.lms.arrays;

import java.util.Arrays;

public class RotateArray_189 {
    public static void rotate(int[] nums, int k)
    {
        int carry = 0;
        for(int i=0;i<k;i++)
        {
            for(int j=0; j<nums.length;j++)
            {
                if(j==0)
                {
                    carry = nums[0];
                    nums[0] = nums[nums.length-1];
                }
                else {
                    int temp = nums[j];
                    nums[j] =  carry;
                    carry = temp;
                }
            }
        }
        System.out.println("A:"+ Arrays.toString(nums));
    }

    public static void main(String[] args)
    {
        rotate(new int[]{1,2,3,4,5,6,7}, 3);
    }
}
