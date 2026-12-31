class Solution {
    public int backTracking(int[] nums, int target, int curr, int[] dp){
        if(curr==target){
            return 1;
        }
        if(curr>target) return 0;
        if(dp[curr]!=0) return dp[curr];
        for(int num:nums){
            dp[curr] = dp[curr] + backTracking(nums,target,curr+num,dp);
        }
        return dp[curr];
        // backTracking(nums,target,curr+nums[i],i+1);


    }
    public int combinationSum4(int[] nums, int target) {
        int[] dp = new int[target+1];
        // Arrays.fill(dp,-1);
        return backTracking(nums,target,0,dp);  
        // return total[0];
        
    }
}