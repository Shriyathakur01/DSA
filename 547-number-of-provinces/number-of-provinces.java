class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        boolean[]vis=new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                count++;
                bfs(i,isConnected,vis,n);
            }
        }
        return count;
    }

    private void bfs(int src,int[][]isConnected,boolean[]vis,int n){
        vis[src]=true;
        Queue<Integer>q=new LinkedList<>();
        q.add(src);
        while(!q.isEmpty()){
            int curr=q.poll();
            for(int j=0;j<n;j++){
                if(isConnected[curr][j]==1 && !vis[j]){
                    vis[j]=true;
                    q.add(j);
                }
            }
        }
    }
}