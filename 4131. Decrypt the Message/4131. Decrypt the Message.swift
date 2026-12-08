/*
 * Problem: 4131. Decrypt the Message
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/decrypt-the-message/
 * Language: swift
 * Date: 2026-12-08
 */

class Solution {
    func decryptMessage(_ s: String) -> String {
        var res=""
        let strs=s.split(separator: " ")
        for i in 0..<strs.count {
            res+=getString(String(strs[i]))
            if i<strs.count-1 {
                res+=" "
            }
        }
        return res
    }

    func getString(_ s: String) -> String {
        let chrs = Array(s) 
        var res=""
        var r=s.count-1
        var n=0
        var base=1
        while chrs[r] != "#" {
           n+=base*Int(chrs[r].asciiValue!-Character("0").asciiValue!)
           base*=10
           r-=1
        }
        var l=0
        let aVal = Int(Character("a").asciiValue!)
        while l<r {
            res += String(UnicodeScalar(((Int(chrs[l].asciiValue!) - aVal - n) % 26 + 26) % 26 + aVal)!)
            l+=1
        }
        return res
    }
}
