class Solution {
    static int[]dp;
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n=arr.length;
        dp=new int[n];
        Arrays.fill(dp,-1);
        return helper(arr,0,k);
    }

    private int helper(int[]arr,int i,int k){
        int n=arr.length;
        if(i==n) return 0;
        if(dp[i]!=-1) return dp[i];
        int maxel=0;
        int maxsum=0;
        for(int j=i;j<Math.min(i+k,n);j++){
            maxel=Math.max(maxel,arr[j]);
            int len=j-i+1;
            int sum=len*maxel+helper(arr,j+1,k);
            maxsum=Math.max(maxsum,sum);
            
        }
        return dp[i]=maxsum;
    }
}