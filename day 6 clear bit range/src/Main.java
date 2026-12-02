class Solution {
    int clearBitsInRange(int n, int i, int j) {
        int a = (~0 << (j + 1));     // 1s before j
        int b = (1 << i) - 1;        // 1s after i
        int mask = a | b;            // combine
        return n & mask;
    }
}