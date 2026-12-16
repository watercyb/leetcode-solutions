/*
 * Problem: Unknown Problem
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/smallest-balanced-split-queries/
 * Language: kotlin
 * Date: 2026-12-16
 */

class Solution {
    fun balancedSplits(s: String, queries: Array<String>): IntArray {
        val sums=Array(s.length){IntArray(27)}
        val seens=IntArray(27)
        for (i in 0 until s.length) {
            seens[s[i]-'a'+1]=1
            var sum=0
            for (j in 1 until 27) {
                sum+=seens[j]
                sums[i][j]=sum
            }
        }
        seens.fill(0)
        for (i in s.length-1 downTo 1) {
            seens[s[i]-'a'+1]=1
            var sum=0
            for (j in 1 until 27) {
                sum+=seens[j]
                sums[i-1][j]-=sum
            }
        }
        val res=IntArray(queries.size)
        for (i in 0 until queries.size) {
            res[i]=binarySearch(sums, queries[i][0]-'a', queries[i][1]-'a'+1)
        }
        return res
    }

    fun binarySearch(sums: Array<IntArray>, a: Int, b: Int): Int {
        if (get(sums[0],a,b)>0||get(sums[sums.size-2],a,b)<0) return -1
        var l=0
        var r=sums.size-2
        while (l<r) {
            val mid=(l+r)/2
            if (get(sums[mid], a, b)>=0) {
                r=mid
            } else {
                l=mid+1
            }
        }
        if (get(sums[l],a,b)!=0) return -1
        return l
    }

    fun get(arr: IntArray, a: Int, b: Int): Int {
        return arr[b]-arr[a];
    }
}
