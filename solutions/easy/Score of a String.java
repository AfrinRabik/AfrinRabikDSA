// Title: Score of a String
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/score-of-a-string/

class Solution 
{
    public int scoreOfString(String s) 
    {
        for(int i=0;i<s.length()-1;i++)
        {
        System.out.print((int)s.charAt(0));
        return sum;
            sum+=Math.abs((int)s.charAt(i)-(int)s.charAt(i+1));
        }
    }
        int sum=0;
}
