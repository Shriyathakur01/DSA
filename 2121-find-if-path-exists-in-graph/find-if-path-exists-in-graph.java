class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[]e:edges){
            int u=e[0];
            int v=e[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[]vis=new boolean[n];
        return dfs(source,vis,destination,adj);
    }

    private boolean dfs(int src,boolean[]vis,int dst,ArrayList<ArrayList<Integer>>adj){
        vis[src]=true;
        if(src==dst) return true;
        for(int x:adj.get(src)){
            if(!vis[x]){
                if(dfs(x,vis,dst,adj)) return true;
            }
        }
        return false;
    }
}