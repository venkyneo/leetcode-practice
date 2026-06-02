package com.lms.arrays;

import java.util.Arrays;

public class PlusOne_66 {

    public static int[] plusOne(int[] digits) {
        for(int i=digits.length-1;i>=0;i--)
        {
            System.out.println("A:Index->"+i+"   Value->"+digits[i]);
            int sum = digits[i] + 1;
            //check if the addition values is greater than 9 then take carry
            if(sum > 9)
            {
                System.out.println("B:Index->"+i+"   Value->"+digits[i]);
                digits[i] = 0;
            }
            else {
                System.out.println("C:Index->"+i+"   Value->"+digits[i]);
                digits[i] = sum;
                return digits;
            }
        }
        System.out.println("D");
        int[] result = new int[digits.length+1];
        result[0] = 1;
        return result;
    }
    public static void main(String[] args)
    {
        System.out.println(Arrays.toString(plusOne(new int[]{8,9,9})));
    }
}
