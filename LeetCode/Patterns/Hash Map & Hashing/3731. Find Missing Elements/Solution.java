class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            max=Math.max(max,nums[i]);
        }
        for(int i=0;i<nums.length;i++)
        {
            min=Math.min(min,nums[i]);
        }
        for(int i=min;i<=max;i++)
        {
            boolean b=false;
            for(int j=0;j<nums.length;j++)
            {
                if(i==nums[j])
                {
                    b=true;
                    break;
                }
                
            }
            if(b==false)
            {
            list.add(i);
            }
        }
        return list;
    }
}