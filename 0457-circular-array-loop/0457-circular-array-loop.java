class Solution {
    public boolean dfs(int node, int[] nums, ArrayList<ArrayList<Integer>> adj, boolean[] visited, boolean[] pathVisited){
        visited[node] = true;
        pathVisited[node] = true;

        for (int neighbour: adj.get(node)){
            if (neighbour == node){
                pathVisited[node] = false;
                return false;
            } else if ((nums[node] > 0) != (nums[neighbour] > 0)){
                pathVisited[node] = false;
                return false;
            } else if (!visited[neighbour]){
                if (dfs(neighbour, nums, adj, visited, pathVisited)) return true;
            } else if (pathVisited[neighbour]) return true;
        }

        pathVisited[node] = false;
        return false;
    }
    public boolean circularArrayLoop(int[] nums){
        int n = nums.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++){
            adj.add(new ArrayList<Integer>());
        }

        for (int i = 0; i < n; i++){
            int next = ((i + nums[i])%n + n)%n;
            adj.get(i).add(next);
        }

        boolean[] visited = new boolean[n];
        boolean[] pathVisited = new boolean[n];

        for (int i = 0; i < n; i++){
            if (!visited[i]){
                if (dfs(i, nums, adj, visited, pathVisited)){
                    return true;
                }
            }

        }
        
        return false;
    }
}