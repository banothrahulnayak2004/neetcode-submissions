class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        dfs(nums, new ArrayList<>(), new boolean[nums.length], ans);
        return ans;
    }
    void dfs(int[] nums, List<Integer> cur, boolean[] used, List<List<Integer>> ans) {
        if (cur.size() == nums.length) {
            ans.add(new ArrayList<>(cur));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            used[i] = true;
            cur.add(nums[i]);
            dfs(nums, cur, used, ans);
            cur.remove(cur.size() - 1);
            used[i] = false;
        }
    }
}