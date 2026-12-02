class Solution {
    public int pivotIndex(int[] nums) 
    {
    int leftsum=0;
    int rightsum=0;
    int n=nums.length;
    int tot=0;
    for(int i=0;i<n;i++)
    {
        tot+=nums[i];
    }  
    if(tot==nums[0])
    {
        return 0;
    }  
    for(int i=0;i<n;i++)
    {
        leftsum+=nums[i];
        if(leftsum==rightsum)
        {
            return i;
        }
        rightsum=tot-leftsum;
    }
    return -1;
    }
}