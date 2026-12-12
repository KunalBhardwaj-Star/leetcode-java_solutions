class Solution {
    public long maxProduct(int[] nums) {
        long first= Long.MIN_VALUE;
        long second = Long.MIN_VALUE;

        for(int x : nums){
            x = Math.abs(x);
            if(first < x){
                second = first;
                first = (long)x;
            } else if(second < x)
                second = (long)x;
        }

        return first * second * 100000L;
    }
}