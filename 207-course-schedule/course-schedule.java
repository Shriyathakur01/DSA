class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        for(int[]p:prerequisites){
            adj.get(p[1]).add(p[0]);
        }
        boolean[]vis=new boolean[numCourses];
        boolean[]path=new boolean[numCourses];
        for(int i=0;i<numCourses;i++){
            if(!vis[i]){
                if(dfs(i,vis,path,adj)) return false;
            }
        }
        return true;
    }

    private boolean dfs(int node,boolean[]vis,boolean[]path,ArrayList<ArrayList<Integer>>adj){
        vis[node]=true;
        path[node]=true;

        for(int x:adj.get(node)){
            if(!vis[x]){
                if(dfs(x,vis,path,adj)) return true;
            }
            else if(path[x]) return true;
        }
        path[node]=false;
        return false;
    }
}