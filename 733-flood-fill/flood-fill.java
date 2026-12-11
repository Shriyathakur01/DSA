class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int src=image[sr][sc];
        if(src==color) return image;
        dfs(image,sr,sc,src,color);
        return image;

    }

    private void dfs(int[][]image,int i,int j,int src,int color){
        int n=image.length;
        int m=image[0].length;
        if(i<0 || i>=n || j<0 || j>=m || image[i][j]!=src) return; //we will visit only those who have color same as starting pixels
        image[i][j]=color;
        dfs(image,i-1,j,src,color);
        dfs(image,i+1,j,src,color);
        dfs(image,i,j-1,src,color);
        dfs(image,i,j+1,src,color);
    }
}