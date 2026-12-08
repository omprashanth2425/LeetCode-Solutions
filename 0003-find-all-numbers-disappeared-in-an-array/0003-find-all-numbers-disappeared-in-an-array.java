class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        Set<Integer> hs = new HashSet<>();
        int i;

        for(int num :nums ){
            hs.add(num);
        }
        List<Integer> res = new ArrayList<>();

        for(i=1;i<=n;i++){
            if(!hs.contains(i)){
                res.add(i);
            }
        }

       
        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna