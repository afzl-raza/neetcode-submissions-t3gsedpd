class Solution {
    public int minSquares(int n, int[] dp){
        if(n==0) return 0;
        if(dp[n]!=Integer.MAX_VALUE) return dp[n];
        int minCoins = Integer.MAX_VALUE;
        for(int i=1;i*i<=n;i++){
            int sqare = i*i;
            int remaining = minSquares(n-sqare,dp);
            minCoins = Math.min(minCoins,remaining+1);
            
        }
        return dp[n]= minCoins;
    }
    public int numSquares(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        return minSquares(n,dp);
        
    }
}