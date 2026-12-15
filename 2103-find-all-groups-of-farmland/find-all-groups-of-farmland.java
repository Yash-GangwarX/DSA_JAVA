
class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length;
        int[][] temp = new int[m * n][4];
        int k = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int r = i, c = j;

                    while (r + 1 < m && land[r + 1][j] == 1) r++;
                    while (c + 1 < n && land[i][c + 1] == 1) c++;

                    temp[k][0] = i;
                    temp[k][1] = j;
                    temp[k][2] = r;
                    temp[k][3] = c;
                    k++;

                    for (int x = i; x <= r; x++)
                        for (int y = j; y <= c; y++)
                            land[x][y] = 0;
                }
            }
        }

        return java.util.Arrays.copyOf(temp, k);
    }
}
