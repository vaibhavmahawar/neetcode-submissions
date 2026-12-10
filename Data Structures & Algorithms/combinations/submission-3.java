class Solution {
    private List<List<Integer>> res;
    public List<List<Integer>> combine(int n, int k) {
        res = new ArrayList<>();
        backtrack(n, k, 1, new ArrayList<>());
        return res;
    }
    private void backtrack(int n, int k, int start, List<Integer> comb) {
        if (comb.size() == k) {
            res.add(new ArrayList<>(comb));
            return;
        }
        for (int i = start; i <= n; i++) {
            comb.add(i);
            backtrack(n, k, i + 1, comb);
            comb.remove(comb.size() - 1);
        }
    }
}