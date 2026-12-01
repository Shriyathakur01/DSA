class Solution {
    public int nthUglyNumber(int n) {
        int[]dp=new int[n+1];
        dp[0]=1;
        int i2=0;
        int i3=0;
        int i5=0;
        for(int i=1;i<n+1;i++){
            int a=dp[i2]*2;
            int b=dp[i3]*3;
            int c=dp[i5]*5;
            int min=Math.min(a,Math.min(b,c));
            if(a==min)i2++;
            if(b==min)i3++;
            if(c==min)i5++;
            dp[i]=min;
        }
        return dp[n-1];
    }
}