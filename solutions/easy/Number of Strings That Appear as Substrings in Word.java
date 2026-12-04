// Title: Number of Strings That Appear as Substrings in Word
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/number-of-strings-that-appear-as-substrings-in-word/

class Solution 
{
    public int numOfStrings(String[] patterns, String word) 
    {
        int count=0;
        for(int i=0;i<patterns.length;i++)
        {
            String w=patterns[i];
        }
            if(word.contains(w))
            {
                count++;
            }
    }
        return count;
}
