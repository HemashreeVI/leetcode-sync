
import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        HashMap<Integer, Stack<Integer>> graph = new HashMap<>();
        HashMap<Integer, Integer> in = new HashMap<>();
        HashMap<Integer, Integer> out = new HashMap<>();

        // Build graph and calculate degrees
        for (int[] p : pairs) {

            int u = p[0];
            int v = p[1];

            graph.putIfAbsent(u, new Stack<>());
            graph.get(u).push(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Find starting vertex
        int start = pairs[0][0];

        for (int node : graph.keySet()) {

            int outgoing = out.getOrDefault(node, 0);
            int incoming = in.getOrDefault(node, 0);

            if (outgoing - incoming == 1) {
                start = node;
                break;
            }
        }

        // Hierholzer's Algorithm
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> path = new ArrayList<>();

        st.push(start);

        while (!st.isEmpty()) {

            int curr = st.peek();

            if (graph.containsKey(curr) && !graph.get(curr).isEmpty()) {

                int next = graph.get(curr).pop();
                st.push(next);

            } else {

                path.add(st.pop());
            }
        }

        // Reverse path
        Collections.reverse(path);

        // Convert vertices into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}
