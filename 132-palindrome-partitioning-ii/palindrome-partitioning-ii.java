class Solution {
    static int[][]dp;
    static boolean[][]pal;
    public int minCut(String s) {
        int n=s.length();
        dp=new int[n][n];
        pal=new boolean[n][n];
        for(int i=n-1;i>=0;i--){
            for(int j=i;j<n;j++){
                if(s.charAt(i) == s.charAt(j)) {
                    if(j-i <= 2 || pal[i+1][j-1]) {
                        pal[i][j] = true;
                    }
                }
            }
        }

        for(int[]d:dp){
            Arrays.fill(d,-1);
        }
        return helper(s,0,n-1);
    }

    private int helper(String s,int i,int j){
        if(i>=j || pal[i][j])return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int min=Integer.MAX_VALUE;
        
        for(int k=i;k<j;k++){
            if(pal[i][k]){
                int cuts=1+helper(s,k+1,j);
                min=Math.min(min,cuts);
            }
        }
        return dp[i][j]=min;
    }

    // private boolean check(String s,int i,int j){
    //     while(i<j){
    //         if(s.charAt(i)!=s.charAt(j)) return false;
    //         i++;
    //         j--;
    //     }
    //     return true;
    // }
}