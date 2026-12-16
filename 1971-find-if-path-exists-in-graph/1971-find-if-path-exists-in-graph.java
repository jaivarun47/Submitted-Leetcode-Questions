class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination){
        if (source == destination) return true;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for (int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(source);
        visited[source] = true;

        while(!queue.isEmpty()){
            int currentNode = queue.poll();
                if (currentNode == destination){
                    return true;
                }
            for (int neighbour: adj.get(currentNode)){
                if (!visited[neighbour]){
                    visited[neighbour] = true;
                    queue.offer(neighbour);
                }

            }
        }
        return false;
    }
}