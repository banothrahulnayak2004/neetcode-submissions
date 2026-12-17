class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        dfs(nums, 0, new ArrayList<>(), ans);
        return ans;
    }
    void dfs(int[] nums, int index, List<Integer> cur, List<List<Integer>> ans) {
        if (index == nums.length) {
            ans.add(new ArrayList<>(cur));
            return;
        }
        cur.add(nums[index]);
        dfs(nums, index + 1, cur, ans);
        cur.remove(cur.size() - 1);
        dfs(nums, index + 1, cur, ans);
    }
}