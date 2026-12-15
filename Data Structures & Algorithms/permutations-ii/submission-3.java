class Solution {
    private Map<Integer, Integer> count;
    private List<List<Integer>> res;
    public List<List<Integer>> permuteUnique(int[] nums) {
        res = new ArrayList<>();
        count = new HashMap<>();
        List<Integer> perm = new ArrayList<>();
        for (int n : nums) {
            count.put(n, count.getOrDefault(n, 0) + 1);
        }
        dfs(nums, perm);
        return res;
    }
    private void dfs(int[] nums, List<Integer> perm) {
        if (perm.size() == nums.length) {
            res.add(new ArrayList<>(perm));
            return;
        }
        for (int n : count.keySet()) {
            if (count.get(n) > 0) {
                perm.add(n);
                count.put(n, count.get(n) - 1);
                dfs(nums, perm);
                count.put(n, count.get(n) + 1);
                perm.remove(perm.size() - 1);
            }
        }
    }
}