package com.lms.arrays;

import java.util.Arrays;

public class GOG_RearrangeArray {

//    Given an array arr[] of size n where every element is in the range from 0 to n-1. Rearrange the given array so that the transformed array arrT[i] becomes arr[arr[i]].
//    NOTE: arr and arrT are both same variables, representing the array before and after transformation respectively.
//
//    Examples:
//
//    Input: arr[] = [1,0]
//    Output: [0, 1]
//    Explanation: arr[arr[0]] = arr[1] = 0, arr[arr[1]] = arr[0] = 1 So, arrT becomes [0, 1]
//    Input: arr[] = [4,0,2,1,3]
//    Output: [3, 4, 2, 0, 1]
//    Explanation: arr[arr[0]] = arr[4] = 3, arr[arr[1]] = arr[0] = 4, arr[arr[2]] = arr[2] = 2, arr[arr[3]] = arr[1] = 0, arr[arr[4]] = arr[3] = 1 and so on So, arrT becomes [3, 4, 2, 0, 1]
//    Constraints:
//            1 ≤ n ≤ 105
//            0 ≤ arr[i] < n

    public void arrange(int[] arr) {

        int n = arr.length;
        //phase 1 main logic arr[i] = old + (new % n) * n
        //then phase 2 divide by n arr[i] = arr[i]/n
        // newvalue = arr[arr[i] % n] % n
        for(int i=0; i<arr.length; i++){
            int oldValue = arr[i] % n;
            int newValue = arr[oldValue] % n;
            arr[i] = oldValue + newValue * n;
        }

        for(int j=0; j<n; j++){
            arr[j] = arr[j]/n;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        GOG_RearrangeArray obj = new GOG_RearrangeArray();
        obj.arrange(new int[]{4,0,2,1,3});
    }
}
