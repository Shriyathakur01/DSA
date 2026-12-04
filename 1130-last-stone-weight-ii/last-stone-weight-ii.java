class Solution {
    static int [][]dp;
    public int lastStoneWeightII(int[] stones) {
        int n=stones.length;
        int sum=0;
        for(int x:stones){
            sum+=x;
        }
        int target=sum/2;
        dp=new int[n+1][target+1];
        for(int[]rows:dp){
            Arrays.fill(rows,-1);
        }
        return helper(stones,n-1,sum,0);
    }

    private int helper(int[]arr,int ind,int total,int sum){
        int target=total/2;
        if(ind<0) return Math.abs(total-2*sum);
        if(dp[ind][sum]!=-1) return dp[ind][sum];
        int n_take=helper(arr,ind-1,total,sum);
        int take=Integer.MAX_VALUE;
        if(sum+arr[ind]<=target){
            take=helper(arr,ind-1,total,sum+arr[ind]);
        }
        return dp[ind][sum]=Math.min(take,n_take);
        
    }
}