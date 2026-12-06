class Solution:
    def simulateArray(self, nums: list[int], k: int) -> list[int]:
        n = len(nums)
        for _ in range(k):
            nums = [n+(1 if i>0 and n>nums[i-1] else 0) - (1 if i<len(nums)-1 and n<= nums[i+1] else 0) for i,n in enumerate(nums)]
        return nums                    

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna