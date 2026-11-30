// Title: Minimum Moves to Equal Array Elements III
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/minimum-moves-to-equal-array-elements-iii/

class Solution {
    public int minMoves(int[] nums) {
       for(int i=0;i<nums.length;i++)
       {
        max=Math.max(max,nums[i]);
       }
       for(int i=0;i<nums.length;i++)
       {
        res+=(Math.abs(nums[i]-max));
       }
    }
       int res=0;
        int max=Integer.MIN_VALUE;
       return res;
}
