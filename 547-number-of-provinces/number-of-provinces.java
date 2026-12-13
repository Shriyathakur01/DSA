class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        boolean[]vis=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                count++;
                dfs(i,isConnected,vis);
            }
        }

        return count;
    }

    private void dfs(int i,int[][]arr,boolean[]vis){
        vis[i]=true;
        int n=arr.length;
        for(int j=0;j<n;j++){
            if(arr[i][j]==1 && !vis[j]){
                dfs(j,arr,vis);
            }
        }
    }
}