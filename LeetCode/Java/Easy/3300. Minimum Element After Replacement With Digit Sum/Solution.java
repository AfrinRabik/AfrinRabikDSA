class Solution 
{
    public int minElement(int[] nums) 
    {
       
       for(int i=0;i<nums.length;i++)
       {
        int r=0;int sum=0;
        while(nums[i]!=0)
        {
            r=nums[i]%10;
            sum=sum+r;
            nums[i]=nums[i]/10;
        }
        nums[i]=sum;
       }
       int min=Integer.MAX_VALUE;
       for(int i=0;i<nums.length;i++)
       {
        min=Math.min(min,nums[i]);
       }
       return min;
    }
}