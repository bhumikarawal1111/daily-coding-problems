class Solution {
    public boolean isCycleDFS(int src, boolean vis[] , boolean stack[], int[][] edges){
        vis[src] = true;
        stack[src] = true;

        //loop for neighbors
        for(int i=0; i<edges.length; i++){
            int v = edges[i][0];
            int u = edges[i][1];

            if(u==src){//v is neighbor
                if(!vis[v]){
                    if(isCycleDFS(v,vis,stack,edges)){
                        return true;
                    }
                } 
                else if(stack[v]){
                    return true;
                }

            }
        }
        stack[src]= false;
        return false;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int v = numCourses;
        boolean vis[] = new boolean[v];
        boolean stack[] = new boolean[v];

        for(int i=0; i<v; i++){
            if(!vis[i]){
               if(isCycleDFS(i, vis, stack, prerequisites)){
                   return false;
               }
            }
        }


    return true;

    }
}