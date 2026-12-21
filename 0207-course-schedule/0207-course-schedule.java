class Solution {
    public boolean dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited, boolean[] pathVisited, Stack<Integer> stack){
        visited[node] = true;
        pathVisited[node] = true;

        for (int neighbour: adj.get(node)){
            if (!visited[neighbour]){
                if (dfs(neighbour, adj, visited, pathVisited, stack)) return true;
            } else if (pathVisited[neighbour]) return true;
        }

        pathVisited[node] = false;
        stack.push(node);
        return false;
    }
    public boolean canFinish(int numCourse, int[][] prerequisites){
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        boolean[] visited = new boolean[numCourse];
        boolean[] pathVisited = new boolean[numCourse];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < numCourse; i++) {
            adj.add(new ArrayList<>());
        }


        for (int i = 0; i < prerequisites.length; i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        for (int i = 0; i < numCourse; i++){
            if (!visited[i]) {
                if (dfs(i, adj, visited, pathVisited, stack)) {
                    return false;
                }
            }
        }

        return true;
    }    
}