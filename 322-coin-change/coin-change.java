class Solution {
    static int[]dp;
    public int coinChange(int[] coins, int amount) {
        dp=new int[amount+1];
        Arrays.fill(dp,Integer.MAX_VALUE-1);
        dp[0]=0;
        
        for(int i=1;i<=amount;i++){
            for(int j=0;j<coins.length;j++){
                if(coins[j]<=i){
                    int take=1+dp[i-coins[j]];
                    dp[i]=Math.min(take,dp[i]);
                }
            }
        }
        if(dp[amount]==Integer.MAX_VALUE-1) return -1;
        return dp[amount];
    }
}