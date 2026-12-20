
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long maxSum = 0;
        long minSum = 0;

        int[] left = new int[n];
        int[] right = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() &&
                   nums[st.peek()] <= nums[i]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() &&
                   nums[st.peek()] < nums[i]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        for (int i = 0; i < n; i++) {
            long l = i - left[i];
            long r = right[i] - i;

            maxSum += (long) nums[i] * l * r;
        }

        st.clear();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() &&
                   nums[st.peek()] >= nums[i]) {
                st.pop();
            }

            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() &&
                   nums[st.peek()] > nums[i]) {
                st.pop();
            }

            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        for (int i = 0; i < n; i++) {
            long l = i - left[i];
            long r = right[i] - i;

            minSum += (long) nums[i] * l * r;
        }

        return maxSum - minSum;
    }
}
