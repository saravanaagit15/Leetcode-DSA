class Solution:
    def moveZeroes(self, nums: List[int]) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        left=0
        right=len(nums)-1
        for i in range(len(nums)):
            if nums[i]!=0:
                nums[left]=nums[i]
                left+=1
        while left<=right:
            nums[right]=0
            right-=1