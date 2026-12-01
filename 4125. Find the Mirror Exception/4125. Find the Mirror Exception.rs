/*
 * Problem: 4125. Find the Mirror Exception
 * Difficulty: Easy
 * Link: https://leetcode.com/problems/find-the-mirror-exception/
 * Language: rust
 * Date: 2026-12-01
 */

impl Solution {
    pub fn find_mirror_exception(nums: Vec<i32>) -> i32 {
        let mut seens=[false;101];
        for num in &nums {
            seens[*num as usize]=true;
        }
        for num in &nums {
            let mut n1=*num;
            let mut n2=0;
            while n1>0 {
                n2=n2*10+n1%10;
                n1/=10;
            }
            if !seens[n2 as usize] {
                return *num;
            }
        }
        return -1;
    }
}
