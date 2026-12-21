class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int jumps = 0;
        int currEnd = 0;
        int maxReach = 0;

        if(n == 0 || n == 1) return 0;

        for(int i = 0; i < n; i++) {
            maxReach = Math.max(maxReach, i + nums[i]);

            if(i == currEnd) {
                jumps++;
                currEnd = maxReach;
            }

            if(currEnd >= n - 1) break;
        }

        return jumps;
    }
}