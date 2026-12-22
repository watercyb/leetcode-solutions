/*
 * Problem: 4144. Sum of Subarray Extremum Ratios I
 * Difficulty: Easy
 * Link: https://leetcode.com/problems/sum-of-subarray-extremum-ratios-i/
 * Language: rust
 * Date: 2026-12-22
 */

impl Solution {
    pub fn extremum_ratio_sum(nums: Vec<i32>) -> f64 {
        let mut res=0_f64;
        for i in 0..nums.len() {
            let mut max=0_f64;
            let mut min=101_f64;
            for j in i..nums.len() {
                max=max.max(nums[j] as f64);
                min=min.min(nums[j] as f64);
                res+=max/min;
            }
        }
        return res;
    }
}
