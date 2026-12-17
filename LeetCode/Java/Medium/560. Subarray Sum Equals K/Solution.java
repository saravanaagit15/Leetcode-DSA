class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> hs = new HashMap<>();
        int p=0;
        int count=0;
        hs.put(0,1);
        for(int i=0;i<nums.length;i++)
        {
            p+=nums[i];
            int r = p-k;
            if(hs.containsKey(r))
            {
                count+=hs.get(r);
                
            }
            hs.put(p,hs.getOrDefault(p,0)+1);
        }
        return count;
        
    }
}