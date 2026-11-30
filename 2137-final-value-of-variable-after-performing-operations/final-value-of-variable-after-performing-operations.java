class Solution 
{
    public int finalValueAfterOperations(String[] operations) 
    {
        int x=0;
        for(int i=0;i<operations.length;i++)
        {
            String word=operations[i];
           char ch[]=word.toCharArray();
            if(word.contains("+"))
            {
                x++;
            }
            if(word.contains("-"))

            {
                x--;
            }
        }
        return x;
    }
}