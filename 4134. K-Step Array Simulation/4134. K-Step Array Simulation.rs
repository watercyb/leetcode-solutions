/*
 * Problem: 4134. K-Step Array Simulation
 * Difficulty: Easy
 * Link: https://leetcode.com/problems/k-step-array-simulation/
 * Language: rust
 * Date: 2026-12-07
 */

impl Solution {
    pub fn simulate_array(nums: Vec<i32>, k: i32) -> Vec<i32> {
        if (k==0) {
            return nums;
        }
        let mut next=vec![0; nums.len()];
        next[0]=nums[0];
        for i in 1..nums.len() {
            if nums[i]>nums[i-1] {
                next[i]=nums[i]+1;
            } else {
                next[i]=nums[i];
            }
        }
        for i in 0..nums.len()-1 {
            if nums[i]<=nums[i+1] {
                next[i]-=1;
            }
        }
        return Self::simulate_array(next,k-1);
    }
}
