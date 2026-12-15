class Solution {
    public void dfs(int[][] isConnected, int i , boolean vis[]){
        vis[i] = true;

        int n = isConnected.length;

        for(int j=0; j<n; j++){
            if(!vis[j] && isConnected[i][j] == 1){
                dfs(isConnected, j, vis);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int noOfProvinces = 0;
        int n = isConnected.length;

        boolean vis[] = new boolean[n];

        for(int i=0; i<n; i++){
            if(!vis[i]){
                dfs(isConnected, i, vis);
                noOfProvinces++;
            }
        }
        return noOfProvinces;
    }
}