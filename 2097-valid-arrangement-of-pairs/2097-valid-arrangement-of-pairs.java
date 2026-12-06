
import java.util.*;

class Solution {

    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        HashMap<Integer, Stack<Integer>> graph = new HashMap<>();
        HashMap<Integer, Integer> degree = new HashMap<>();

        // Step 1: Build graph
        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            graph.putIfAbsent(u, new Stack<>());
            graph.get(u).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Step 2: Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {

            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Step 3: DFS
        dfs(start, graph);

        // Step 4: Reverse path
        Collections.reverse(path);

        // Step 5: Build answer
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    public void dfs(int node,
                    HashMap<Integer, Stack<Integer>> graph) {

        while (graph.containsKey(node) &&
               !graph.get(node).isEmpty()) {

            int next = graph.get(node).pop();

            dfs(next, graph);
        }

        path.add(node);
    }
}
