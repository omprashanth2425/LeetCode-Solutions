class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int i,j;
        int n = nums.length;
        int[] num = new int[n];

        for(i=0;i<n;i++){
            int count =0;
            for(j=0;j<n;j++){
                if(nums[j] < nums[i]){
                    count++;
                }
            }
            num[i] = count;
        }
        return num;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna