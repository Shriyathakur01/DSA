class Solution {
    public int numIslands(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        boolean[][]vis=new boolean[n][m];
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1' && !vis[i][j]){
                    count++;
                    helper(grid,i,j,vis);
                }
            }
        }
        return count;
    }

    private void helper(char[][]grid,int i,int j,boolean[][]vis){
        int n=grid.length;
        int m=grid[0].length;
        vis[i][j]=true;
        Queue<int[]>q=new LinkedList<>();
        q.add(new int[]{i,j});
        int[][]dir={{-1,0},{1,0},{0,-1},{0,1}};
        while(!q.isEmpty()){
            int[]curr=q.poll();
            for(int[]d:dir){
                int r=curr[0]+d[0];
                int c=curr[1]+d[1];
                if(r>=0 && r<n && c>=0 && c<m && grid[r][c]=='1'&& !vis[r][c]){
                    q.add(new int[]{r,c});
                    vis[r][c]=true;
                }
            }
            
        }
    }
}