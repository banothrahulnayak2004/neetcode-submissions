class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        dfs(nums, 0, new ArrayList<>(), 0, target, ans);
        return ans;
    }
    void dfs(int[] nums, int index, List<Integer> cur, int sum, int target, List<List<Integer>> ans) {
        if (sum == target) {
            ans.add(new ArrayList<>(cur));
            return;
        }
        if (index == nums.length || sum > target) {
            return;
        }
        cur.add(nums[index]);
        dfs(nums, index, cur, sum + nums[index], target, ans);
        cur.remove(cur.size() - 1);
        dfs(nums, index + 1, cur, sum, target, ans);
    }
}