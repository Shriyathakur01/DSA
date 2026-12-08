class Solution {
    static int[][]dp;
    public int findTargetSumWays(int[] nums, int target) {
        int n=nums.length;
        int total=0;
        for(int x:nums){
            total+=x;
        }
        if(target>total || target<-total) return 0;
        int offset=total;
        dp=new int[n][2*total+1];
        for(int[]d:dp){
            Arrays.fill(d,-1);
        }
        return helper(nums,target,0,0,offset);
    }

    private int helper(int[]arr,int target,int index,int sum,int offset){
        if(index==arr.length){
            if(sum==target) return 1;
            return 0;
        }
        int dpindex=sum+offset;
        if(dp[index][dpindex]!=-1) return dp[index][dpindex];

        int add=helper(arr,target,index+1,sum+arr[index],offset);
        int sub=helper(arr,target,index+1,sum-arr[index],offset);

        return dp[index][dpindex]=sub+add;
    }
}