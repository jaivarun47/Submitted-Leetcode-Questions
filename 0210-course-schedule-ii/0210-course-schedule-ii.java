class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites){
        int[] indegree = new int[numCourses];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < numCourses; i++){
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < prerequisites.length; i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        for (int[] row: prerequisites){
            indegree[row[0]]++;
        }



        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < numCourses; i++){
            if (indegree[i] == 0) queue.add(i);
        }

        ArrayList<Integer> topo = new ArrayList<>();

        while (!queue.isEmpty()){
            int node = queue.poll();
            topo.add(node);

            for (int neighbour: adj.get(node)){
                indegree[neighbour]--;
                if (indegree[neighbour] == 0) queue.add(neighbour);
            }
        }

        if (topo.size() != numCourses) return new int[]{};
        return topo.stream().mapToInt(Integer::intValue).toArray();
    }    
}