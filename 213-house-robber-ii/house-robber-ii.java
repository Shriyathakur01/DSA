class Solution {
    static int[] dp1;
    static int[] dp2;
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        dp1=new int[n];
        dp2=new int[n];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
        return Math.max(helper(nums,0,n-2,dp1),helper(nums,1,n-1,dp2));
    }
    private int helper(int[]nums,int start,int end,int[]dp){
        if(start>end)return 0;
        if(dp[start]!=-1) return dp[start];
        int take=nums[start]+helper(nums,start+2,end,dp);
        int n_take=helper(nums,start+1,end,dp);
        return dp[start]=Math.max(take,n_take);
    }
}