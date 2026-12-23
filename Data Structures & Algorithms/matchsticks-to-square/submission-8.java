class Solution {
    public boolean makesquare(int[] matchsticks) {
        int length = Arrays.stream(matchsticks).sum() / 4;
        int[] sides = new int[4];
        if (Arrays.stream(matchsticks).sum() % 4 != 0) return false;
        Arrays.sort(matchsticks);
        reverse(matchsticks);
        return backtrack(0, matchsticks, sides, length);
    }
    private boolean backtrack(int i, int[] matchsticks, int[] sides, int length) {
        if (i == matchsticks.length) {
            return true;
        }
        for (int j = 0; j < 4; j++) {
            if  (sides[j] + matchsticks[i] <= length) {
                sides[j] += matchsticks[i];
                if (backtrack(i + 1, matchsticks, sides, length)) {
                    return true;
                }
                sides[j] -= matchsticks[i];
            } 
        }
        return false;
    }
    private void reverse(int[] matchsticks) {
        for (int i = 0; i < matchsticks.length / 2; i++) {
            int temp = matchsticks[i];
            matchsticks[i] = matchsticks[matchsticks.length - 1 - i];
            matchsticks[matchsticks.length - 1 - i] = temp;
        }
    }
}