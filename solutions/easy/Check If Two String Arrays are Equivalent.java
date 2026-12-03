// Title: Check If Two String Arrays are Equivalent
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/

        {
            s1+=word1[i];
        }
        for(int i=0;i<word2.length;i++)
        {
            s2+=word2[i];
        }
        if(s1.equals(s2)) return true;
        else return false;
    }
}
