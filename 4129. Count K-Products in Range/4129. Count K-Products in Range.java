/*
 * Problem: 4129. Count K-Products in Range
 * Difficulty: Hard
 * Link: https://leetcode.com/problems/count-k-products-in-range/
 * Language: java
 * Date: 2026-12-03
 */

class Solution {
    public int countKProducts(int k, int l, int r) {
        if (!check(1, 0, k, r))
            return 0;
        int[] DP = new int[r + 1];
        Arrays.fill(DP, Integer.MAX_VALUE);
        DP[1] = 0;
        int left = 1;
        int right = 1;
        for (int i = 0; i < k; i++) {
            int[] DPNext = new int[r + 1];
            Arrays.fill(DPNext, Integer.MAX_VALUE);
            for (int j = left; j <= r / right; j++) {
                if (DP[j] == Integer.MAX_VALUE)
                    continue;
                int n = DP[j];
                int lim = check1(j, k - i, r);
                while (n < lim) {
                    n++;
                    int next = n * j;
                    if (next >= DPNext.length)
                        break;
                    DPNext[next] = Math.min(DPNext[next], (int) n);
                }
            }
            DP = DPNext;
            left *= i + 1;
            right++;
        }
        int res = 0;
        for (int i = l; i <= r; i++) {
            if (DP[i] != Integer.MAX_VALUE)
                res++;
        }
        return res;
    }

    public int check1(long num, int k, int lim) {
        return (int) Math.pow((double) (lim + 1) / num, 1.0 / k);
    }

    public boolean check(long num, int n, int k, int lim) {
        while (k > 0) {
            num *= ++n;
            if (num > lim)
                return false;
            k--;
        }
        return true;
    }
}
