class Solution {
    public int  triboDp(int i, int[] dp){
        if(i==0 || i==1) return i;
        else if(i==2) return 1;
        if(dp[i]!=-1) return dp[i];
        return dp[i] = triboDp(i-1,dp)+triboDp(i-2,dp)+triboDp(i-3,dp);
    }
    public int tribonacci(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        return triboDp(n,dp);
        
    }
}