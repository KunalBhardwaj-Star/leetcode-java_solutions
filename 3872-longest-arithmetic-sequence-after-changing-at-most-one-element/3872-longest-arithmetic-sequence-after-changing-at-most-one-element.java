
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;
        int m = n - 1;

        int[] diff = new int[m];

        for (int i = 0; i < m; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        int[] left = new int[m];
        left[0] = 1;

        for (int i = 1; i < m; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        int[] right = new int[m];
        right[m - 1] = 1;

        for (int i = m - 2; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int maxRun = 0;

        for (int i = 0; i < m; i++) {
            maxRun = Math.max(maxRun, left[i]);
        }

        int ans = Math.min(n, maxRun + 2);

        for (int i = 0; i < m - 1; i++) {

            int sum = diff[i] + diff[i + 1];

            if (sum % 2 != 0) {
                continue;
            }

            int d = sum / 2;

            int leftLen = 0;
            int rightLen = 0;

            if (i > 0 && diff[i - 1] == d) {
                leftLen = left[i - 1];
            }

            if (i + 2 < m && diff[i + 2] == d) {
                rightLen = right[i + 2];
            }

            int current = leftLen + 2 + rightLen + 1;

            ans = Math.max(ans, current);
        }

        return ans;
    }
}
