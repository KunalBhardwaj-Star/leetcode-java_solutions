class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int maxSum = nums[0];
        int currMax = 0;

        int minSum = nums[0];
        int currMin = 0;

        int total = 0;

        for(int n : nums){
            currMax = Math.max(currMax + n , n);
            currMin = Math.min(currMin + n , n);

            maxSum = Math.max(maxSum , currMax);
            minSum = Math.min(minSum , currMin);

            total += n;
        }

        if(maxSum < 0)
            return maxSum;

        return Math.max(maxSum , total - minSum);
    }
}