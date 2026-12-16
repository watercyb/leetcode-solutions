/*
 * Problem: 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/?envType=daily-question&envId=2026-12-16
 * Language: java
 * Date: 2026-12-16
 */

class Solution {
    public int longestSubarray(int[] nums) {
        int dp1 = 0;
        int dp2 = 0;
        int min = Integer.MIN_VALUE;
        int dp3 = 0;
        int prv = Integer.MIN_VALUE;
        int res = 0;
        for (int num : nums) {
            int nextDp3 = 0;
            if (num >= min)
                nextDp3 = dp2 + 1;
            dp2 = dp1 + 1;
            min = prv;
            if (num >= prv) {
                dp1++;
                nextDp3 = Math.max(nextDp3, dp3 + 1);
            } else {
                dp1 = 1;
                nextDp3 = Math.max(nextDp3, 0);
            }
            if (prv != Integer.MIN_VALUE && nextDp3 < 2) {
                nextDp3 = 2;
            }
            dp3 = nextDp3;
            prv = num;
            res = Math.max(Math.max(Math.max(res, dp1), dp2), dp3);
        }
        return res;
    }
}
