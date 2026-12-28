
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;
                if (r + 1 < n) diff[r + 1]--;
            }
        }

        int active = 0, gap = 0, ans = 0;

        for (int x : diff) {
            active += x;

            if (active == 0) {
                gap++;
            } else {
                ans += (gap + 2) / 3;
                gap = 0;
            }
        }

        return ans + (gap + 2) / 3;
    }
}
