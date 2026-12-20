class Solution {
    public final int MOD = 1_000_000_007;
    public int countGoodArrays(int[] nums) {
        int n = nums.length;
        long[] prev = new long[102];

        for(int v = 1; v <= nums[0]; v++) {
            prev[v] = 1;
        }

        for(int i = 1; i < n; i++) {
            long[] curr = new long[102];
            for(int v = 1; v <= nums[i]; v++) {
                curr[v] = (prev[v - 1] + prev[v] + prev[v + 1]) % MOD;
            }
            prev = curr;
        }

        long allWays = 0;
        for(int v = 1; v <= nums[n - 1]; v++) {
            allWays = (allWays + prev[v]) % MOD;
        }

        return (int) allWays;
    }
}