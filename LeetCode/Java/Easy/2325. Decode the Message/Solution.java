class Solution 
{
    public String decodeMessage(String key, String message) 
    {
        char text[]=key.replaceAll(" ","").toCharArray();
        char alph[]=new char[26];int index=0;
        for(char i='a';i<='z';i++)
        {
            alph[index++]=i;
        }
        HashSet<Character> set=new LinkedHashSet<>();
        for(char c:text)
        {
            set.add(c);
        }
        char temp[]=new char[set.size()];
        int ind=0;
        for(char l:set)
        {
            temp[ind++]=l;
        }
        String res="";
        for(int i=0;i<message.length();i++)
        {
             if(message.charAt(i)==' ')
                {
                    res+=" ";
                    continue;
                }
            for(int j=0;j<temp.length;j++)
            {
                if(message.charAt(i)==temp[j])
                {
                    res+=alph[j];
                    break;
                }
               
            }
        }
return res;
    }
}