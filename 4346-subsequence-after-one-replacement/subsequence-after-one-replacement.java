
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length(), n = t.length();
        if (m > n) return false;

        int a = 0, b = 0;

        for (int i = 0; i < n; i++) {
            char c = t.charAt(i);

            if (b < m && s.charAt(b) == c) b++;

            if (a < m) b = Math.max(b, a + 1);

            if (a < m && s.charAt(a) == c) a++;

            if (b == m) return true;
        }

        return false;
    }
}
