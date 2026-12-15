/*
 * Problem: 4141. Longest Subsequence With Prime Differences II
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/longest-subsequence-with-prime-differences-ii/
 * Language: kotlin
 * Date: 2026-12-15
 */

class Solution {
    fun longestGoodSubsequence(nums: IntArray): Int {
        val dp=IntArray(nums.size)
        var res=0
        for (i in 0 until nums.size) {
            var max=0
            for (j in i-1 downTo 0) {
                if (dp[j]>max&&!nonPrimes[Math.abs(nums[i]-nums[j])])
                    max=dp[j]
            }
            dp[i]=max+1
            res=Math.max(res, max+1)
        }
        return res
    }

    companion object {
        var nonPrimes=BooleanArray(10000001){false}

        init {
            nonPrimes[0]=true
            nonPrimes[1]=true
            for (i in 2..(Math.sqrt(nonPrimes.size.toDouble()).toInt())) {
                if (!nonPrimes[i]) {
                    for (j in i*i until nonPrimes.size step i) {
                        nonPrimes[j]=true
                    }
                }
            }
        }
    }
}
