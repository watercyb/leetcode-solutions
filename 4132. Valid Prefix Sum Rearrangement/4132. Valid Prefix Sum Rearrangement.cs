/*
 * Problem: 4132. Valid Prefix Sum Rearrangement
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/valid-prefix-sum-rearrangement/
 * Language: csharp
 * Date: 2026-12-08
 */

public class Solution {
    public int[] RearrangeArray(int[] nums, long k) {
        Array.Sort(nums);
        long sum=0;
        for (int i=0;i<nums.Length-1;i++) {
            sum+=nums[i];
            if (sum==k) {
                if (nums[0]==nums[nums.Length-1]) {
                    return [];
                }
                int temp=nums[0];
                for (int j=0;j<i;j++) {
                    nums[j]=nums[j+1];
                }
                nums[i]=nums[nums.Length-1];
                nums[nums.Length-1]=temp;
                return nums;
            } else if (sum>k) {
                return nums;
            }
        }
        if (sum+nums[nums.Length-1]==k) return [];
        return nums;
    }
}
