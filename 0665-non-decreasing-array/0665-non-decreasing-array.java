class Solution {
    public boolean checkPossibility(int[] nums) {
        int violations = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i - 1] > nums[i]) {           // ← actual decrease
                violations++;
                if (violations > 1) return false;

                if (i >= 2 && nums[i - 2] > nums[i]) {
                    nums[i] = nums[i - 1];         // raise nums[i]
                } else {
                    nums[i - 1] = nums[i];         // lower nums[i-1]
                }
            }
        }

        return true;
    }
}   