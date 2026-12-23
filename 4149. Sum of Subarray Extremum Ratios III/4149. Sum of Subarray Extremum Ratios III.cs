/*
 * Problem: 4149. Sum of Subarray Extremum Ratios III
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/sum-of-subarray-extremum-ratios-iii/
 * Language: csharp
 * Date: 2026-12-23
 */

public class Solution {
    public long ExtremumRatioSum(int[] nums) {
        long res=0;
        int prv=-1;
        int count=0;
        for (int i=0;i<nums.Length;i++) {
            if (nums[i]==prv) {
                count++;
                res+=count;
            } else {
                count=1;
                res++;
                prv=nums[i];
            }
        }
        return res;
    }
}
