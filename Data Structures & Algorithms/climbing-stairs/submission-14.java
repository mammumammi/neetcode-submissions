class Solution {
    public int climbStairs(int n) {
        //memoization

        int dp[] = new int[n+1];// this array is used to store number of distinct ways per index
        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2;i<=n;i++){
            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n];

    }
}
