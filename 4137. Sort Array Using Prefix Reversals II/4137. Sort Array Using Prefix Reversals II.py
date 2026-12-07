#
# Problem: 4137. Sort Array Using Prefix Reversals II
# Difficulty: Hard
# Link: https://leetcode.com/problems/sort-array-using-prefix-reversals-ii/
# Language: python3
# Date: 2026-12-07


class Solution:
    def sortArray(self, nums: list[int], pre: list[int], cost: list[int]) -> int:
        n = len(nums)
        start = tuple(nums)
        target = tuple(range(n))
        operations = list(zip(pre, cost))
        pq = [(0, start)]
        seens = set()
        while pq:
            curr_cost, state = heapq.heappop(pq)
            if state in seens:
                continue
            seens.add(state)
            if state == target:
                return curr_cost
            for length, operation_cost in operations:
                next_state = state[:length][::-1] + state[length:]
                if next_state not in seens:
                    heapq.heappush(pq, (curr_cost + operation_cost, next_state))
        return -1
