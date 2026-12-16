class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n=grid.length;
        if(grid[0][0]==1||grid[n-1][n-1]==1) return -1;
        int[][]dist=new int[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(dist[i],-1);
        }

        int[]row={-1,-1,-1,0,0,1,1,1};
        int[]col={-1,0,1,-1,1,-1,0,1};
        Queue<int[]>q=new LinkedList<>();
        dist[0][0]=1;
        q.add(new int[]{0,0});
        while(!q.isEmpty()){
            int[]curr=q.poll();
            int r=curr[0];
            int c=curr[1];

            if(r==n-1 && c==n-1){
                return dist[r][c];
            }

            for(int i=0;i<8;i++){
                int newRow=r+row[i];
                int newCol=c+col[i];

                if(newRow>=0 && newRow<n &&
                   newCol>=0 && newCol<n &&
                   grid[newRow][newCol]==0 &&
                   dist[newRow][newCol]==-1){

                   dist[newRow][newCol]=dist[r][c]+1;
                   q.add(new int[]{newRow,newCol});
                }
            }
        }
        return -1;
    }
}