class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Stack<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            adj.computeIfAbsent(u, k -> new Stack<>()).push(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : outdegree.keySet()) {
            int out = outdegree.getOrDefault(node, 0);
            int in = indegree.getOrDefault(node, 0);

            if (out - in == 1) {
                start = node;
                break;
            }
        }

        Stack<Integer> st = new Stack<>();
        List<Integer> path = new ArrayList<>();

        st.push(start);

        while (!st.isEmpty()) {

            int node = st.peek();

            if (adj.containsKey(node) && !adj.get(node).isEmpty()) {

                int next = adj.get(node).pop();
                st.push(next);

            } else {

                path.add(st.pop());
            }
        }

        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}