class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int c = 0;
        for(int i = 0 ; i<nums.length ; i++)
        { int l = i;
           int sum = 0;
            while(l < nums.length)
            {
                sum = sum + nums[l];
                if(sum == goal)
                {
                    c++;
                }
                l++;
            }
        }
        return c;
    }
}