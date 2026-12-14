class Pair{
    int i;
    int j;
    int time;

    Pair(int i, int j, int time){
        this.i = i;
        this.j = j; 
        this.time = time;
    }

}
class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int ans =0;

        boolean vis[][] = new boolean[n][m];

        Queue<Pair> q = new LinkedList<>();

        //find all src and add to q

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] == 2){
                    q.add(new Pair(i,j,0));
                    vis[i][j] = true;
                }
            }
        }

        while(q.size()>0){
            Pair curr = q.remove();
            int i = curr.i, j = curr.j, t = curr.time;

            ans = Math.max(ans, t);

            //check valid neighbor, not visited and value=1(fresh orange)

            //1- top
            if(i-1 >=0 && !vis[i-1][j] && grid[i-1][j] ==1){
                q.add(new Pair(i-1,j,t+1));
                vis[i-1][j] = true;
            }
            //2- right
            if(j+1 <m && !vis[i][j+1] && grid[i][j+1] ==1){
                q.add(new Pair(i,j+1,t+1));
                vis[i][j+1] = true;
            }
            //3- down
            if(i+1 <n && !vis[i+1][j] && grid[i+1][j] ==1){
                q.add(new Pair(i+1,j,t+1));
                vis[i+1][j] = true;
            }
            //4- left
            if(j-1>=0 && !vis[i][j-1] && grid[i][j-1] ==1){
                q.add(new Pair(i,j-1,t+1));
                vis[i][j-1] = true;
            }

        }

        //chek for fresh orange
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] ==1 && !vis[i][j]){
                    return -1;
                }
            }
        }

        return ans;

        
    }
}