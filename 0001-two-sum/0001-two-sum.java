class Solution {
    public int[] twoSum(int[] nums, int target) {
        int p1 = -1 , p2 = -1;

        for(int i = 0 ; i < nums.length ; i++){
            for(int j = i + 1 ; j < nums.length ; j++){
                if(nums[i] + nums[j] == target){
                    p1 = i;
                    p2 = j;
                }
            }
        }

        return new int[] {p1 , p2};
    }
}