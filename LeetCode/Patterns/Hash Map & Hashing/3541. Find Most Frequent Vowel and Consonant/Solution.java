class Solution 
{
    public int maxFreqSum(String s) 
    {
        ArrayList<Character> v= new ArrayList<>();ArrayList<Character> c=new ArrayList<>();
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u')
            {
                    v.add(s.charAt(i));
            }
            else 
            {
                c.add(s.charAt(i));
            }
        }
        TreeMap<Character,Integer> vow=new TreeMap<>();
        TreeMap<Character,Integer> con=new TreeMap<>();
        for(int i=0;i<v.size();i++){
            vow.put(v.get(i),vow.getOrDefault(v.get(i),0)+1);
        }
        for(int i=0;i<c.size();i++)
        {
            con.put(c.get(i),con.getOrDefault(c.get(i),0)+1);
            
        }
        int max1=0;
        int max2=0;
        for(Map.Entry<Character,Integer> entry:vow.entrySet())
        {
            max1=Math.max(entry.getValue(),max1);
        }
        for(Map.Entry<Character,Integer> entry:con.entrySet())
        {
            max2=Math.max(entry.getValue(),max2);
        }
       System.out.print(vow);
        return max1+max2;
    }
}