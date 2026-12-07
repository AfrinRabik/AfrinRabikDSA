class Solution 
{
    public String firstPalindrome(String[] words) 
    {
        for(int i=0;i<words.length;i++)
        {
            String w=words[i];String res="";
            for(int j=w.length()-1;j>=0;j--)
            {
                res+=w.charAt(j);
            }
            if(res.equals(w))
            {
                return res;
            }
        }
        return "";
    }
}