class Solution {
    public int climbStairs(int n) {
        int dp[] = new int[n+1];

        int ans = distinctWays(dp, n);
        return ans;
    }

    public int distinctWays(int dp[], int n) {
        if(n <= 2) return n;

        if(dp[n] != 0) return dp[n];

        dp[n] = distinctWays(dp, n-1) + distinctWays(dp, n-2);

        return dp[n];
    }
}