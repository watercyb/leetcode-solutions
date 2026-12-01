/*
 * Problem: 4126. Count Valid K-Distance Strings
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/count-valid-k-distance-strings/
 * Language: swift
 * Date: 2026-12-01
 */

class Solution {
    func countValidStrings(_ n: Int, _ k: Int) -> Int {
        return pow(25, n-k)*pow(26,k)%mod
    }

    let mod=1_000_000_007;

    func pow(_ a: Int, _ b: Int) -> Int {
        var a=a
        var b=b
        var res=1
        while b>0 {
            if (b&1)==1 {
                res=res*a%mod
            }
            a=a*a%mod
            b>>=1
        }
        return res
    }
}
