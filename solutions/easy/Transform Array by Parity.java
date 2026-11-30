// Title: Transform Array by Parity
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/transform-array-by-parity/

        }
            {
                nums[i]=0;
            }
            else 
            {
              nums[i]=1;
            }
        Arrays.sort(nums);
        return nums;
    }
}
