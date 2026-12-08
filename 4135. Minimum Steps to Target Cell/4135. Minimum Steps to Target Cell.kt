/*
 * Problem: 4135. Minimum Steps to Target Cell
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/minimum-steps-to-target-cell/
 * Language: kotlin
 * Date: 2026-12-08
 */

class Solution {
    fun minStepsToTarget(grid: Array<IntArray>, target: IntArray): Int {
        val r=grid.size
        val l=grid[0].size
        val seens=HashSet<Int>()
        val dq=ArrayDeque<Int>()
        dq.addLast(target[0]*l+target[1])
        seens.add(target[0]*l+target[1])
        var step=0;
        while (!dq.isEmpty()) {
            var size=dq.size
            while (size>0) {
                val c=dq.removeFirst()
                val x=c/l
                val y=c%l
                if ((grid[x][y] and 1)!=0) {
                    if (x>0){
                        if (seens.add(c-l))
                            dq.addLast(c-l)
                    } else {
                        return step+1
                    }
                }
                if ((grid[x][y] and 4)!=0) {
                    if (x<r-1){
                        if (seens.add(c+l))
                            dq.addLast(c+l)
                    } else {
                        return step+1
                    }
                }
                if ((grid[x][y] and 8)!=0) {
                    if (y>0){
                        if (seens.add(c-1))
                            dq.addLast(c-1)
                    } else {
                        return step+1
                    }
                }
                if ((grid[x][y] and 2)!=0) {
                    if (y<l-1){
                        if (seens.add(c+1))
                            dq.addLast(c+1)
                    } else {
                        return step+1
                    }
                }
                size--
            }
            step++
        }
        return -1
    }
}
