class Solution 
{
    public String mapWordWeights(String[] words, int[] weights) 
    {
             char ch[]=new char[26];int ind=0;
             for(char i='a';i<='z';i++)
             {
                ch[ind++]=i;
             }
             ArrayList<Integer> list=new ArrayList<>();
             for(int i=0;i<words.length;i++)
             {
                int index=0;
                String s=words[i];
                int sum=0;int r=0;
                for(int j=0;j<s.length();j++)
                {
                    sum += weights[s.charAt(j) - 'a'];
                }
                if(sum<26)
                {
                    r=sum;
                }
                else
                {
                    r=sum%26;
                }
                list.add(r);
             }
             String res="";
             for(int i=0;i<list.size();i++)
             {
                
                    res+=ch[25-(list.get(i))];
                
             }
             return res;
    }
}