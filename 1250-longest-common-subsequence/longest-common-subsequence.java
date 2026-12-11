class Solution {
    static int[][]dp;
    public int longestCommonSubsequence(String text1, String text2) {
        int m=text1.length();
        int n=text2.length();
        dp=new int[m+1][n+1];
        for(int []x:dp){
            Arrays.fill(x,-1);
        }
        return helper(text1,text2,m,n);
    }

    private int helper(String s1,String s2,int i,int j){
        if(i==0 || j==0)return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        else if(s1.charAt(i-1)==s2.charAt(j-1)) return dp[i][j]=1+helper(s1,s2,i-1,j-1);
        else{
            return dp[i][j]=Math.max(helper(s1,s2,i-1,j),helper(s1,s2,i,j-1));
        }
    }
}