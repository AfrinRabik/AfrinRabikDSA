class Solution 
{
    public int[] leftRightDifference(int[] nums) 
    {
        int arr[]=new int[nums.length];
        int arr2[]=new int[nums.length];
        arr[0]=0;
        arr2[nums.length-1]=0;
  
      

        for(int i=1;i<nums.length;i++)
        {
            arr[i]=nums[i-1]+arr[i-1];
        }
        for(int i=nums.length-2;i>=0;i--)
        {
            arr2[i]=nums[i+1]+arr2[i+1];
        }
 


 
 
 for(int i=0;i<arr.length;i++)
 {
    nums[i]=Math.abs(arr[i]-arr2[i]);
 }
 return nums;
    }
}