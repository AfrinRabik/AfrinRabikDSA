// Title: Weighted Word Mapping
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/weighted-word-mapping/

                {
                int sum=0;int r=0;
                for(int j=0;j<s.length();j++)
                String s=words[i];
                    sum += weights[s.charAt(j) - 'a'];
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
             String res="";
             for(int i=0;i<list.size();i++)
