/*
 * Problem: 4140. Count Pairs With Equal Digit Sum and Index Gap
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/count-pairs-with-equal-digit-sum-and-index-gap/
 * Language: swift
 * Date: 2026-12-15
 */

class Solution {
    func countPairs(_ nums: [Int], _ d: Int) -> Int {
        var dp=Array(repeating: 0, count: 82)
        var res=0
        for i in d..<nums.count {
            dp[sum(nums[i-d])]+=1
            res+=dp[sum(nums[i])]
        }
        return res
    }

    func sum(_ num: Int) -> Int {
        var num=num
        var res=0
        while num>0 {
            res+=num%10
            num/=10
        }
        return res
    }
}
