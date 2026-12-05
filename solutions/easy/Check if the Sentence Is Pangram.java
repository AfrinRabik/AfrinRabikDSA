// Title: Check if the Sentence Is Pangram
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/check-if-the-sentence-is-pangram/

    public boolean checkIfPangram(String sentence) 
    {
        HashMap<Character,Integer> map=new HashMap<>();
        char ch[]=sentence.toCharArray();
        for(int i=0;i<ch.length;i++)
        {
            map.put(ch[i],map.getOrDefault(ch[i],0)+1);
        }
        if(map.size()==26)return true;
    }
        else return false;
}
{
class Solution 
