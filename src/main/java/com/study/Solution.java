package com.study;

import java.util.HashSet;
import java.util.Set;

class Solution {
    public static void main(String[] args) {
        String s = "pwwkew";


        System.out.println(lengthOfLongestSubstring(s));
    }

    public static int lengthOfLongestSubstring(String s) {
        int length = 0;
        int maxLength = 0;
        Set<Character> set = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            while (set.contains(s.charAt(i))) {
                set.remove(s.charAt(length));
                length++;
            }

            set.add(s.charAt(i));

            maxLength = Math.max(maxLength, i - length + 1);
        }

        return maxLength;
    }
}


