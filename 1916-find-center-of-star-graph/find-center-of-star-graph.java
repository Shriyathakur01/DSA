class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer,Integer>map=new HashMap<>();
        int maxfreq=0;
        int el=0;
        for(int[]row:edges){
            for(int x:row){
                int count=map.getOrDefault(x,0)+1;
                map.put(x,count);

                if(count>maxfreq){
                    maxfreq=count;
                    el=x;
                }
            }
        }
        return el;
    }
}