class Solution 
{
    public int reverseDegree(String s) 
    {
        int arr[]=new int[26];int index=0;
        for(int i=arr.length;i>0;i--)
        {
            arr[index++]=i;
        }
        int ind=0;
        char temp[]=new char[arr.length];
        for(char i='z';i>='a';i--)
        {
            temp[ind++]=i;
        }int k=0;
        char ch[]=s.toCharArray();int sum=0;
        for(int i=0;i<ch.length;i++)
        {
            int product=1;
          for(int j=0;j<temp.length;j++)
          {
            if(ch[i]==temp[j])
            {
                product=(i+1)*(j+1);
               sum=sum+product;
                break;
            }
            
          }
        }
     
        return sum;
    }
}