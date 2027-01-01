class Solution {
    public int maxProduct(int[] nums) {
        int max=nums[0];
        int min=nums[0];
        int ans=nums[0];
        for(int i=1;i<nums.length;i++){
            int n=nums[i];
            int prevMax=max;
            int prevMin=min;

            max=Math.max(n,Math.max(prevMax*n,prevMin*n));
            min=Math.min(n,Math.min(prevMax*n,prevMin*n));
            ans=Math.max(ans,max);
        }
        return ans;
    }
}