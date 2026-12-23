
import java.util.*;

class Solution {
    private List<String> ans;
    private char[] path;
    private int n;

    public List<String> generateParenthesis(int n) {
        this.n = n;
        ans = new ArrayList<>();
        path = new char[2 * n];
        dfs(0, 0, 0);
        return ans;
    }

    private void dfs(int pos, int open, int close) {
        if (pos == 2 * n) {
            ans.add(new String(path));
            return;
        }

        if (open < n) {
            path[pos] = '(';
            dfs(pos + 1, open + 1, close);
        }

        if (close < open) {
            path[pos] = ')';
            dfs(pos + 1, open, close + 1);
        }
    }
}
