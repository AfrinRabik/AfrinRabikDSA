class Solution 
{
    public String reversePrefix(String s, int k) 
    {
        int left=0;
        int right=k-1;
        char ch[]=s.toCharArray();
        while(left<right)
        {
            char temp=ch[left];
            ch[left]=ch[right];
            ch[right]=temp;
            left++;
            right--;
        }
    
    String res="";
    for(int i=0;i<ch.length;i++)
    {
        res+=ch[i];
    }
    return res;
    }
}