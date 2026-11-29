class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] passChange = new int[1001];
        for (int[] t : trips) {
            int numPass = t[0];
            int start = t[1];
            int end = t[2];
            passChange[start] += numPass;
            passChange[end] -= numPass;
        }
        int curPass = 0;
        for (int i = 0; i < 1001; i++) {
            curPass += passChange[i];
            if (curPass > capacity) {
                return false;
            }
        }
        return true;
    }
}