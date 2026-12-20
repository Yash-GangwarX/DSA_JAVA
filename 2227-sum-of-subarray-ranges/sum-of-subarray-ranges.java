
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        int[] maxStack = new int[n];
        int[] minStack = new int[n];
        int maxTop = -1, minTop = -1;
        long ans = 0;

        for (int i = 0; i <= n; i++) {
            while (maxTop >= 0 && (i == n || nums[maxStack[maxTop]] <= nums[i])) {
                int j = maxStack[maxTop--];
                int left = maxTop >= 0 ? maxStack[maxTop] : -1;
                ans += (long) nums[j] * (j - left) * (i - j);
            }

            while (minTop >= 0 && (i == n || nums[minStack[minTop]] >= nums[i])) {
                int j = minStack[minTop--];
                int left = minTop >= 0 ? minStack[minTop] : -1;
                ans -= (long) nums[j] * (j - left) * (i - j);
            }

            if (i < n) {
                maxStack[++maxTop] = i;
                minStack[++minTop] = i;
            }
        }

        return ans;
    }
}
