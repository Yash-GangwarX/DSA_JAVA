
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, ArrayDeque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            degree.merge(p[0], 1, Integer::sum);
            degree.merge(p[1], -1, Integer::sum);
        }

        int start = pairs[0][0];

        for (int x : degree.keySet())
            if (degree.get(x) == 1) {
                start = x;
                break;
            }

        int n = pairs.length, top = 0, k = 0;
        int[] stack = new int[n + 1], path = new int[n + 1];
        stack[top++] = start;

        while (top > 0) {
            int u = stack[top - 1];
            ArrayDeque<Integer> q = graph.get(u);

            if (q != null && !q.isEmpty())
                stack[top++] = q.removeLast();
            else
                path[k++] = stack[--top];
        }

        int[][] ans = new int[n][2];

        for (int i = 0; i < n; i++) {
            ans[i][0] = path[n - i];
            ans[i][1] = path[n - i - 1];
        }

        return ans;
    }
}
