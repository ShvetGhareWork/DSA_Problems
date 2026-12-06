class Solution {
    private Map<Integer, Integer> map = new HashMap<>();

    private int find(int x) {
        map.putIfAbsent(x, x);
        if(map.get(x) != x) map.put(x, find(map.get(x)));

        return map.get(x);
    }

    private boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if(rootX == rootY) return false;
        map.put(rootX, rootY);
        return true;
    }

    public int minOperations(int[] nums) {
        int n = nums.length;
        int minOps = 0;

        for(int i = 0; i < n; i++) {
            if(union(nums[i], nums[n - i - 1])) minOps++;
        }

        return minOps;
    }
}