/*
 * Problem: 2256. Minimum Average Difference
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/minimum-average-difference/?envType=daily-question&envId=2026-12-08
 * Language: javascript
 * Date: 2026-12-08
 */

/**
 * @param {number[]} nums
 * @return {number}
 */
var minimumAverageDifference = function (nums) {
    let left = 0;
    let right = 0;
    for (let num of nums) {
        right += num;
    }
    let res = -1;
    let min = right + 1;
    const last = Math.floor(right / nums.length);
    for (let i = 0; i < nums.length - 1; i++) {
        left += nums[i];
        right -= nums[i];
        const diff = Math.abs(Math.floor(left / (i + 1)) - Math.floor(right / (nums.length - i - 1)));
        if (diff < min) {
            min = diff;
            res = i;
        }
    }
    if (last < min) return nums.length - 1;
    return res;
};
