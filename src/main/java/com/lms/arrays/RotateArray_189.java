package com.lms.arrays;

import java.util.Arrays;

public class RotateArray_189 {
    public static class Solution{

        private int[] nums;
        public Solution(){
        }


        public void rotate(int[] nums, int k){
            this.nums = nums;
            int n = nums.length;
             k = k % n;

             reverse(0, n-1);

             reverse(0, k-1);

             reverse(k,n-1);

             System.out.println(Arrays.toString(nums));
        }

        private void reverse(int i, int j)
        {
            while(i<j)
            {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
                j--;
            }
        }

    }
    private int[] nums;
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

    private void reverse(int i, int j){
        while(i<j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }

    public static void main(String[] args)
    {
        Solution sol = new Solution();
        sol.rotate( new int[]{1,2,3,4,5,6,7,8}, 3);
    }
}
