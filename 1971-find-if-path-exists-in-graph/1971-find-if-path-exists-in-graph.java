class Solution {
    public static boolean hasPath(ArrayList<Integer>[] graph, int src, int dest, boolean vis[]){
        if(src == dest){
            return true;
        }
        vis[src] = true;
        for(int i=0; i<graph[src].size(); i++){
            int neighbour = graph[src].get(i);
            //e.dest = neighbour
            if(!vis[neighbour] && hasPath(graph, neighbour, dest, vis)){
                return true;
            }
        }
        return false;
    }
    public boolean validPath(int n, int[][] edges, int src, int dest) {
        ArrayList<Integer>[] graph = new ArrayList[n];

        for(int i=0; i<n; i++){
            graph[i] = new ArrayList<>();
        }
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            graph[u].add(v);
            graph[v].add(u);
        }

        boolean[] vis = new boolean[n];
        return hasPath(graph, src, dest, vis);
    }
}