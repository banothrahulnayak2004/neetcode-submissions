class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        dfs(candidates, 0, new ArrayList<>(), 0, target, ans);
        return ans;
    }
    void dfs(int[] candidates, int index, List<Integer> cur, int sum, int target, List<List<Integer>> ans) {
        if (sum == target) {
            ans.add(new ArrayList<>(cur));
            return;
        }
        for (int i = index; i < candidates.length; i++) {
            if (i > index && candidates[i] == candidates[i - 1]) {
                continue;
            }
            if (sum + candidates[i] > target) {
                break;
            }
            cur.add(candidates[i]);
            dfs(candidates, i + 1, cur, sum + candidates[i], target, ans);
            cur.remove(cur.size() - 1);
        }
    }
}