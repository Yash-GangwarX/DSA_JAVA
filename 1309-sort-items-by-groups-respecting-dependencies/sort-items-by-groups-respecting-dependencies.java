
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groups = m;

        for (int i = 0; i < n; i++)
            if (group[i] == -1) group[i] = groups++;

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[groups];

        for (int i = 0; i < n; i++) itemGraph[i] = new ArrayList<>();
        for (int i = 0; i < groups; i++) groupGraph[i] = new ArrayList<>();

        int[] itemIn = new int[n], groupIn = new int[groups];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                if (group[i] == group[prev]) {
                    itemGraph[prev].add(i);
                    itemIn[i]++;
                } else {
                    groupGraph[group[prev]].add(group[i]);
                    groupIn[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topo(itemGraph, itemIn);
        List<Integer> groupOrder = topo(groupGraph, groupIn);

        if (itemOrder.size() != n || groupOrder.size() != groups)
            return new int[0];

        List<Integer>[] buckets = new ArrayList[groups];
        for (int i = 0; i < groups; i++) buckets[i] = new ArrayList<>();

        for (int x : itemOrder)
            buckets[group[x]].add(x);

        int[] ans = new int[n];
        int k = 0;

        for (int g : groupOrder)
            for (int x : buckets[g])
                ans[k++] = x;

        return ans;
    }

    List<Integer> topo(List<Integer>[] graph, int[] indegree) {
        Queue<Integer> q = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++)
            if (indegree[i] == 0) q.offer(i);

        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);

            for (int v : graph[u])
                if (--indegree[v] == 0) q.offer(v);
        }

        return order;
    }
}
