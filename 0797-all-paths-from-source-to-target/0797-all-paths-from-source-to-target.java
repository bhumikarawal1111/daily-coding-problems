class Solution {
    public void dfs(int[][] graph, int src,int tar, List<List<Integer>> ans, List<Integer> path ){
        if(src == tar){
            // Save a snapshot copy of the current path
            ans.add(new ArrayList<>(path));
            return;
        }
        //loop for neighbors
        for(int i=0; i<graph[src].length; i++){
            int neigh = graph[src][i];

            path.add(neigh);                      // 1. Choose neighbor
            dfs(graph, neigh, tar, ans, path);       // 2. Explore
            path.remove(path.size() - 1);            // 3. Undo (backtrack)
        }
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        int src = 0, tar = graph.length-1;
        List<Integer> path = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();

        path.add(src);
        dfs(graph, src, tar, ans, path);
        return ans;

        
    }
}