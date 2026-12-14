
class Solution {
    public int countPyramids(int[][] grid) {
        int n = grid.length, m = grid[0].length;

        int[][] dp = new int[n][m];
        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 1) {
                    dp[i][j] = 1;

                    if (i - 1 >= 0 && j - 1 >= 0 && j + 1 < m) {
                        dp[i][j] += Math.min(
                            dp[i-1][j],
                            Math.min(dp[i-1][j-1], dp[i-1][j+1])
                        );
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        for (int i = n - 1; i >= 0; i--) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 1) {
                    dp[i][j] = 1;

                    if (i + 1 < n && j - 1 >= 0 && j + 1 < m) {
                        dp[i][j] += Math.min(
                            dp[i+1][j],
                            Math.min(dp[i+1][j-1], dp[i+1][j+1])
                        );
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }
}
