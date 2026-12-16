/*
 * Problem: 4143. Minimum Moves to Reach Target With a Pawn
 * Difficulty: Hard
 * Link: https://leetcode.com/problems/minimum-moves-to-reach-target-with-a-pawn/
 * Language: csharp
 * Date: 2026-12-16
 */

public class Solution {
    public int MinMoves(int[] start, int[] target) {
        if (start[0]==target[0]&&start[1]==target[1]) return 0;
        if (start[1]==target[1]) {
            if (start[0]<target[0]){
                if (start[0]==2) {
                    if (start[0]+2>=target[0]) return 1;
                    if (start[0]==2) {
                        return target[0]-start[0]-1;
                    } else {
                        return target[0]-start[0];
                    }
                } else {
                    return target[0]-start[0];
                }
            }
        }
        int res=0;
        if (start[0]==2) {
            start[0]+=2;
            res++;
        }
        res+=8-start[0];
        int x=8-target[0];
        int y=Math.Abs(start[1]-target[1]);
        if (target[0]==8||start[1]==target[1]||x==y||(x==2&&y==1)||(x==1&&y==2)) return res+1;
        return res+2;
    }
}
