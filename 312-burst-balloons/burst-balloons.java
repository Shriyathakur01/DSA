class Solution {
    static int[][]dp;
    public int maxCoins(int[] nums) {
        int n=nums.length;
        int[]arr=new int[n+2];
        arr[0]=1;
        arr[n+1]=1;
        for(int i=0;i<n;i++){
            arr[i+1]=nums[i];
        }
        dp=new int[n+2][n+2];
        for(int[]x:dp){
            Arrays.fill(x,-1);
        }
        return helper(arr,1,n);
    }

    private int helper(int[]arr,int i,int j){
        if(i>j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int max=0;
        for(int k=i;k<=j;k++){
            int cost=(arr[i-1]*arr[k]*arr[j+1])+
            helper(arr,i,k-1)+helper(arr,k+1,j);
            max=Math.max(max,cost);
        }
        return dp[i][j]=max;
    }
}
