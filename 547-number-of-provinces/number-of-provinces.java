class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        boolean[]vis=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                count++;
                dfs(i,vis,isConnected);
            }
        }
        return count;
    }

    private void dfs(int node,boolean[]vis,int[][]arr){
        vis[node]=true;
        int n=arr[0].length;
        for(int j=0;j<n;j++){
            if(!vis[j] && arr[node][j]==1){
                dfs(j,vis,arr);
            }
        }
    }
}