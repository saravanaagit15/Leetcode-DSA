class Solution {
    public int maxSubArray(int[] nums) {
        
        int m=Integer.MIN_VALUE;
        int c=0;
        for(int i=0;i<nums.length;i++)
        {
            c=Math.max(c+nums[i],nums[i]);
            if(c>m)
            {
                m=c;
            }
        }
        return m;
    }
}