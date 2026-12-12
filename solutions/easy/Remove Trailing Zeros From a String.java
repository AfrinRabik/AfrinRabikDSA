// Title: Remove Trailing Zeros From a String
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/remove-trailing-zeros-from-a-string/

class Solution 
{
    public String removeTrailingZeros(String num) 
    {
        
        return num.replaceAll("0+$","");
    }
}
