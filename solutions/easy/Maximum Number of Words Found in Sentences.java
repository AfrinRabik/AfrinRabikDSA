// Title: Maximum Number of Words Found in Sentences
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/maximum-number-of-words-found-in-sentences/

    public int mostWordsFound(String[] sentences) 
    {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<sentences.length;i++)
        {   int count=0;
            String words[]=sentences[i].split(" ");
            
                count=words.length;
                max=Math.max(max,count);
            

        }
        return max;
