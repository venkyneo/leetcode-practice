package com.lms.arrays;

import java.util.Arrays;

public class TwoSum2_SortedArray_167 {
    public int[] twoSum(int[] numbers, int target) {
//        Input: numbers = [2,7,11,15], target = 9
//        Output: [1,2]
//        Explanation: The sum of 2 and 7 is 9. Therefore, index1 = 1, index2 = 2. We return [1, 2].

        int first = 0;
        int last = numbers.length-1;
        while(first<last){
            int sum = numbers[first]+numbers[last];
            if(sum==target){
                return new int[]{first+1,last+1};
            }
            else if(sum>target){
                last--;
            }
            else {
                first++;
            }
        }
        return new int[]{};
    }
    public static void main(String[] args) {
        TwoSum2_SortedArray_167  obj = new TwoSum2_SortedArray_167();
        System.out.println(Arrays.toString(obj.twoSum(new int[]{2,7,11,15},9)));
    }
}
