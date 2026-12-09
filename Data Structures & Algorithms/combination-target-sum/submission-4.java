class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        res = new ArrayList<List<Integer>>();
        List<Integer> cur = new ArrayList();
        dfs(nums, target, cur, 0, 0);
        return res;
    }
    private void dfs(int[] nums, int target, List<Integer> cur, int i, int total) {
        if (total == target) {
            res.add(new ArrayList(cur));
            return;
        }
        if (target < total || i >= nums.length) {
            return;
        }
        cur.add(nums[i]);
        dfs(nums, target, cur, i, total + nums[i]);
        cur.remove(cur.size() - 1);
        dfs(nums, target, cur, i + 1, total);
    }
}