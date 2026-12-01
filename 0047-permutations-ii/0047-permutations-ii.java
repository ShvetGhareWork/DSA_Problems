class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        Arrays.sort(nums);
        backtrackII(nums, result, new ArrayList<>(), used);
        return result;
    }

    public void backtrackII(int[] nums, List<List<Integer>> result, List<Integer> tempList, boolean[] used) {
        if (tempList.size() == nums.length) {
            result.add(new ArrayList<>(tempList));
        }

        for (int i = 0; i < nums.length; i++) {
            if(used[i]) continue;
            if (i > 0 && nums[i] == nums[i - 1] && used[i - 1]) continue;
            
            used[i] = true;
            tempList.add(nums[i]);
            backtrackII(nums, result, tempList, used);
            tempList.remove(tempList.size() - 1);
            used[i] = false;
        }
    }
}