class Solution {
    public int[] runningSum(int[] nums) {
        int n=nums.length;
        int[] news = new int[n];
        int tot=0;
        for(int i=0;i<n;i++)
        {
            tot+=nums[i];
            news[i]=tot;
        }
        return news;
    }
}