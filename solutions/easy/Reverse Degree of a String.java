// Title: Reverse Degree of a String
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/reverse-degree-of-a-string/

            {
                product=(i+1)*(j+1);
               sum=sum+product;
                break;
            }
            
          }
        }
        System.out.print(Arrays.toString(arr));
        System.out.print(Arrays.toString(temp));
        return sum;
    }
}
