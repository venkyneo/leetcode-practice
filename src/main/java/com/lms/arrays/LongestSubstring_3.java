package com.lms.arrays;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstring_3 {

    public int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        int left=0;
        Map<Character,Integer> map = new HashMap<Character,Integer>();

        for(int right=0; right<s.length();right++)
        {
           char ch = s.charAt(right);

           if(map.containsKey(ch) && map.get(ch) >= left)
           {
               left = map.get(ch) + 1;
           }

           map.put(ch,right);
           maxLength = Math.max(maxLength, (right - left) +1);
        }

        return maxLength;
    }
}
