class Solution 
{
    public String replaceDigits(String s) 
    {
        String res="";
        for(int i=0;i<s.length();i++)
        {
            if(Character.isDigit(s.charAt(i)))
            {
                res+=(char)((int)s.charAt(i-1)+s.charAt(i)-'0');
            }
            else
            {
                res+=s.charAt(i);
            }
        }
        return res;
    }
}