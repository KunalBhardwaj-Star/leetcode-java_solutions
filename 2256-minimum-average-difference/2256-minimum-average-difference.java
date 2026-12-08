class Solution {
    public int minimumAverageDifference(int[] nums) {
        int len = nums.length;

        if(len == 1)
            return 0;

        long[] sum = new long[len];
        sum[0] = (long)nums[0];

        for(int i = 1 ; i < len ; i++){
            sum[i] += sum[i-1] + (long)nums[i];
        }

        long min = Long.MAX_VALUE;
        int idx = -1;

        for(int i = 0 ; i < len ; i++){
            long curr = sum[i];
            long rem = sum[len - 1] - curr;

            long diff = i == len - 1 ? curr / len : Math.abs(curr / (i + 1) - rem / (len - i - 1));
            if(min > diff){
                min = diff;
                idx = i;
            }
        }

        return idx;
    }
}