class Solution {
    private int col = 0, posDiag = 0, negDiag = 0, res = 0;
    public int totalNQueens(int n) {
        res = 0;
        backtrack(0, n);
        return res;
    }
    private void backtrack(int r, int n) {
        if (r == n) {
            res++;
            return;
        }
        for (int c = 0; c < n; c++) {
            if ((col & (1 << c)) > 0 || (posDiag & (1 << (r + c))) > 0 ||
                (negDiag & (1 << (r - c + n))) > 0) {
                continue;
            }
            col ^= (1 << c);
            posDiag ^= (1 << (r + c));
            negDiag ^= (1 << (r - c + n));
            backtrack(r + 1, n);
            col ^= (1 << c);
            posDiag ^= (1 << (r + c));
            negDiag ^= (1 << (r - c + n));
        }
    }
}