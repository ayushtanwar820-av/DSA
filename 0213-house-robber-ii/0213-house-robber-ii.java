class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        if(n == 2) return Math.max(nums[0], nums[1]);
        
        int case1 = helper(nums, 0);
        int case2 = helper(nums, 1);

        return Math.max(case1, case2);
    }

    public int helper(int[] nums, int startIdx){
        int n = nums.length;

        int[] dp = new int[n-1];
        dp[0] = nums[startIdx];
        dp[1] = Math.max(nums[startIdx], nums[startIdx+1]);

        for(int i=2, j=startIdx+2 ; i<n-1 ; i++, j++){
            dp[i] = Math.max(dp[i-1], nums[j]+dp[i-2]);
        }

        return dp[n-2];
    }
}