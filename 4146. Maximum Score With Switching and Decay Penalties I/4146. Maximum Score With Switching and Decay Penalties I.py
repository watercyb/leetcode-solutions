#
# Problem: 4146. Maximum Score With Switching and Decay Penalties I
# Difficulty: Medium
# Link: https://leetcode.com/problems/maximum-score-with-switching-and-decay-penalties-i/
# Language: python3
# Date: 2026-12-23


class Solution:
    def maxScore(
        self, events: list[list[int]], transitionCost: list[list[int]], decay: list[int]
    ) -> int:
        dp = [[-math.inf / 2] * len(events) for _ in range(3)]
        dp[0][0] = events[0][0]
        dp[1][0] = events[0][1]
        dp[2][0] = events[0][2]
        for i in range(1, len(events)):
            max_0 = max(dp[0])
            max_1 = max(dp[1])
            max_2 = max(dp[2])
            for j in range(3):
                for k in range(i, 0, -1):
                    dp[j][k] = dp[j][k - 1] + events[i][j] - k * decay[j]
            dp[0][0] = (
                max(max_1 - transitionCost[1][0], max_2 - transitionCost[2][0])
                + events[i][0]
            )
            dp[1][0] = (
                max(max_0 - transitionCost[0][1], max_2 - transitionCost[2][1])
                + events[i][1]
            )
            dp[2][0] = (
                max(max_0 - transitionCost[0][2], max_1 - transitionCost[1][2])
                + events[i][2]
            )
        return max(map(max, dp))

