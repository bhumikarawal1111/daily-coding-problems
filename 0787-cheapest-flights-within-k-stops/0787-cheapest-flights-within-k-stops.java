class Solution {
    static class Info{
        int v;
        int cost; 
        int stops;
        Info(int v,
        int cost, 
        int stops){
            this.v =v;
            this.cost = cost;
            this.stops = stops;
        }
    }
    static class Edge{
        int src;
        int dest;
        int wt;
        Edge(int src,int dest, int wt){
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }
    public void createGraph(ArrayList<Edge> graph[], int[][] flights){
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<>();
        }
        for(int i=0; i<flights.length; i++){
            int src = flights[i][0];
            int dest = flights[i][1];
            int wt = flights[i][2];

            Edge e = new Edge(src, dest, wt);
            graph[src].add(e);
        }
    }
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<Edge> graph[] = new ArrayList[n];
        createGraph(graph,flights);

        int[]  dist = new int[n];
        //initialize array
        for(int i=0; i<n; i++){
            if(i!=src){
                dist[i] = Integer.MAX_VALUE;
            }
        }
        Queue<Info> q = new LinkedList<>();
        q.add(new Info(src,0,0));

        while(!q.isEmpty()){
            Info curr = q.remove();

            //1. check if stops > k break from loop

            if(curr.stops> k){
                break;
            }

            //2 - check for neighbors
            for(int i=0; i<graph[curr.v].size(); i++){
                Edge e = graph[curr.v].get(i);
                int u = e.src; //src
                int v = e.dest; //dest
                int cost = e.wt; //cost

                //relaxation
                //check bec in java if add to infinity-become -ve val 
                //dist[u] != Integer.MAX_VALUE && d[u] not used curr.cost used
                if(curr.cost + cost < dist[v] && curr.stops <= k ){
                    dist[v] = curr.cost + cost;
                    q.add(new Info(v, dist[v] , curr.stops+1));
                }
            }
        }
        //dest[dist]
        if(dist[dst] == Integer.MAX_VALUE){
            return -1;
        }else{
            return dist[dst];
        }
        
    }
}