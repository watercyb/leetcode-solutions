/*
 * Problem: 4130. Time Needed to Receive Candy
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/time-needed-to-receive-candy/
 * Language: csharp
 * Date: 2026-12-07
 */

public class Solution {
    public int CandyDistribution(int numAdults, int numChildren) {
        numChildren++;
        int min=Math.Min(numAdults/4,numChildren/8);
        numAdults-=min*4;
        numChildren-=min*8;
        int res=min*5;
        if (numChildren==0) return res-5;
        while (numAdults>0) {
            if (numAdults>4) {
                numAdults-=4;
                numChildren-=8;
            } else {
                numChildren-=12-numAdults;
                numAdults=0;
            }
            res+=5;
            if (numChildren<=0) return res-5;
        }
        return res+(numChildren+11)/12*5-5;
    }
}
