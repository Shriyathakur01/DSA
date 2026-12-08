class Solution {
    int[][]dp;
    public int maxCoins(int[] nums) {
        int n=nums.length;
        int[]arr=new int[n+2];
        dp=new int[n+2][n+2];
        arr[0]=1;
        arr[n+1]=1;
        for(int[]d:dp){
            Arrays.fill(d,-1);
        }
        for(int i=0;i<n;i++){
            arr[i+1]=nums[i];
        }
        return helper(arr,1,n);
    }

    private int helper(int[]arr,int i,int j){
        if(i>j) return 0;
        int max=0;
        if(dp[i][j]!=-1) return dp[i][j];
        for(int k=i;k<=j;k++){
            int val=(arr[i-1]*arr[k]*arr[j+1])+helper(arr,i,k-1)+
            helper(arr,k+1,j);
            max=Math.max(max,val);
        }
        return dp[i][j]=max;
    }
}