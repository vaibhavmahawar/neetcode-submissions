class Solution {
    public int subsetXORSum(int[] nums) {
        int res = 0;
        for (int num : nums) {
            res = res | num;
        }
        return res * (int) Math.pow(2, nums.length - 1);
    }
}