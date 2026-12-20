class Solution {
    public long extremumRatioSum(int[] nums) {
        long result = 0;
        long streak = 0;

        for(int i = 0; i < nums.length; i++) {

            if(i > 0 && nums[i - 1] == nums[i]) {
                streak++;
            } else {
                streak = 1;
            }

            result += streak;
        }

        return result;
    }
}