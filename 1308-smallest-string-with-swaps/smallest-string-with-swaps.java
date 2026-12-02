
class Solution {
    int[] parent, size;

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }

    void union(int a, int b) {
        a = find(a);
        b = find(b);

        if (a == b) return;

        if (size[a] < size[b]) {
            int t = a;
            a = b;
            b = t;
        }

        parent[b] = a;
        size[a] += size[b];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (List<Integer> p : pairs)
            union(p.get(0), p.get(1));

        ArrayList<Character>[] groups = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            int r = find(i);
            if (groups[r] == null) groups[r] = new ArrayList<>();
            groups[r].add(s.charAt(i));
        }

        for (ArrayList<Character> g : groups)
            if (g != null) Collections.sort(g);

        int[] pos = new int[n];
        char[] ans = new char[n];

        for (int i = 0; i < n; i++) {
            int r = find(i);
            ans[i] = groups[r].get(pos[r]++);
        }

        return new String(ans);
    }
}
