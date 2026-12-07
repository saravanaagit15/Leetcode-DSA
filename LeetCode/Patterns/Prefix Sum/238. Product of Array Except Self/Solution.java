class Solution {
public int zerop(int[] arr,int in)
{
    int pr=1;
    for(int i=0;i<arr.length;i++)
    {
        if(arr[i]!=0){
        pr*=arr[i];
    }
    }
    return pr/-1;

}
    public int[] productExceptSelf(int[] nums) {
    int p=1;
        for(int i=0;i<nums.length;i++)
        {
            
            
            p*=nums[i];
            
        }

    for(int i=0;i<nums.length;i++)
    {
          if(nums[i]==0)
        {
            nums[i]=zerop(nums,i);
            continue;
        }
        nums[i]=p/nums[i];
      
    }
    return nums;
    }
}