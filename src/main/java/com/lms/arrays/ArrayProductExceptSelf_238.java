package com.lms.arrays;

import java.util.Arrays;

public class ArrayProductExceptSelf_238 {

    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            int product = 1;
            for(int j = 0; j < nums.length; j++){
                if(i != j){
                    product *= nums[j];
                }
            }
            result[i] = product;
        }
        return result;
    }

    public static void main(String[] args) {
        ArrayProductExceptSelf_238 obj = new ArrayProductExceptSelf_238();
        System.out.println(Arrays.toString(obj.productExceptSelf(new int[]{-1,1,0,-3,3})));
    }
}
