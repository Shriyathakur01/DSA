class Solution {
    static int[]dp;
    public int coinChange(int[] coins, int amount) {
        dp=new int[amount+1];
        Arrays.fill(dp,-1);
        int ans=helper(coins,amount);
        if(ans==Integer.MAX_VALUE-1) return -1;
        else return ans;
    }

    private int helper(int[]coins,int amount){
        if(amount==0) return 0;
        if(amount<0) return Integer.MAX_VALUE-1;
        if(dp[amount]!=-1) return dp[amount];
        int min=Integer.MAX_VALUE-1;
        for(int i=0;i<coins.length;i++){
            int take=1+helper(coins,amount-coins[i]);
            min=Math.min(min,take);
        }
        return dp[amount]=min;
    }
}