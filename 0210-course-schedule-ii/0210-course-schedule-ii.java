class Solution {
    public boolean isCycleDFS(int src, boolean[] vis, boolean[] recStack, int[][] edges){
        vis[src] = true;
        recStack[src] = true;

        for(int i=0; i<edges.length; i++){
            int u = edges[i][1]; // prerequisite (comes first)
            int v = edges[i][0]; // course (comes after)

            if(u==src){
                if(!vis[v]){
                    if(isCycleDFS(v,vis,recStack,edges)){
                        return true;
                    }
                }
                else if(recStack[v]){
                    return true;
                }
            }
        }
        recStack[src] = false;
        return false;
    }

    public void topoSort(int src, boolean vis[], Stack<Integer> s2, int[][] edges){

        vis[src] = true;

        for(int i=0; i<edges.length; i++){
            int u = edges[i][1]; // prerequisite (comes first)
            int v = edges[i][0]; // course (comes after)

            if(src == u){
                if(!vis[v]){
                    topoSort(v,vis,s2,edges);
                }
            }
        }
        s2.push(src);

    }
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int n = numCourses; //vertices
        boolean vis[] = new boolean[n];
        boolean[] recStack = new boolean[n];

        // 1. Cycle detection
        for(int i=0; i<n ; i++){
            if(isCycleDFS(i,vis,recStack,prerequisites)){
                return new int[0];
            }
        }

        //topo sort
        Arrays.fill(vis, false);
        Stack<Integer> s2 = new Stack<>();
        int[]  ans = new int[n];

        for(int i=0; i<n ; i++){
            if(!vis[i]){
                topoSort(i,vis,s2, prerequisites);
            }
        }
         int i =0;
        while(s2.size() >0){
            ans[i++] = s2.pop();
        }
        return ans;
        
    }
}