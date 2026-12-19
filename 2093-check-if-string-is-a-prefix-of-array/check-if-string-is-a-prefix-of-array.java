
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();

        for (String w : words) {
            int len = w.length();

            if (i + len > n) return false;

            for (int j = 0; j < len; j++) {
                if (s.charAt(i++) != w.charAt(j)) return false;
            }

            if (i == n) return true;
        }

        return false;
    }
}
