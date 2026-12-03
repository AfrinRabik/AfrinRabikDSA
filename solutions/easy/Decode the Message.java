// Title: Decode the Message
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/decode-the-message/

                {
                    res+=" ";
                    continue;
                }
            for(int j=0;j<temp.length;j++)
            {
                if(message.charAt(i)==temp[j])
                {
                    res+=alph[j];
                    break;
                }
               
            }
