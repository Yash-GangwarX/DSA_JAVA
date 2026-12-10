
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] pos = new int[1000001];

        for (int i = 0; i < nums.length; i++)
            pos[nums[i]] = i + 1;

        for (int[] op : operations) {
            int x = op[0], y = op[1];
            int p = pos[x];

            nums[p - 1] = y;
            pos[x] = 0;
            pos[y] = p;
        }

        return nums;
    }
}
