/*
 * Problem: 4150. Count Good Arrays
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/count-good-arrays/
 * Language: javascript
 * Date: 2026-12-23
 */

/**
 * @param {number[]} nums
 * @return {number}
 */
var countGoodArrays = function (nums) {
    let dp = Array(102).fill(0);
    for (let i = 1; i <= nums[0]; i++) {
        dp[i] = 1;
    }
    for (let i = 1; i < nums.length; i++) {
        let dpNext = Array(102).fill(0);
        for (let j = 1; j <= nums[i]; j++) {
            dpNext[j] = (dp[j - 1] + dp[j] + dp[j + 1]) % 1_000_000_007;
        }
        dp = dpNext;
    }
    let res = 0;
    for (let num of dp) {
        res += num;
    }
    return res % 1_000_000_007;
};
