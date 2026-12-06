/*
 * Problem: 4133. Longest Mirror Subsequence
 * Difficulty: Hard
 * Link: https://leetcode.com/problems/longest-mirror-subsequence/
 * Language: java
 * Date: 2026-12-06
 */

class Solution {
    public int longestMirrorSubsequence(int[] nums) {
        if (nums.length == 1)
            return 1;
        int len = (nums.length + 1) / 2;
        HashSet<Integer>[] sets = getSets(len);
        HashSet<Integer>[][] lefts = new HashSet[nums.length][];
        for (int i = 0; i < nums.length; i++) {
            HashSet<Integer>[] nextSets = getSets(sets);
            for (int j = sets.length - 2; j >= 0; j--) {
                for (int num : sets[j]) {
                    nextSets[j + 1].add(num + nums[i]);
                }
            }
            nextSets[0].add(nums[i]);
            lefts[i] = nextSets;
            sets = nextSets;
        }
        sets = getSets(len);
        HashSet<Integer>[][] rights = new HashSet[nums.length][];
        for (int i = nums.length - 1; i >= 0; i--) {
            HashSet<Integer>[] nextSets = getSets(sets);
            for (int j = sets.length - 2; j >= 0; j--) {
                for (int num : sets[j]) {
                    nextSets[j + 1].add(num + nums[i]);
                }
            }
            nextSets[0].add(nums[i]);
            rights[i] = nextSets;
            sets = nextSets;
        }
        odd(lefts, rights, nums);
        even(lefts, rights, nums);
        return res;
    }

    int res = 1;

    public HashSet<Integer>[] getSets(int len) {
        HashSet<Integer>[] res = new HashSet[len];
        for (int i = 0; i < res.length; i++) {
            res[i] = new HashSet<>();
        }
        return res;
    }

    public HashSet<Integer>[] getSets(HashSet<Integer>[] sets) {
        HashSet<Integer>[] res = new HashSet[sets.length];
        for (int i = 0; i < res.length; i++) {
            res[i] = new HashSet<>();
            res[i].addAll(sets[i]);
        }
        return res;
    }

    public void getMax(HashSet<Integer>[][] lefts, HashSet<Integer>[][] rights, int[] nums, int i, int j) {
        int len = Math.min(i, nums.length - 1 - j);
        if (j + len - i + len + 1 <= res)
            return;
        HashSet<Integer>[] ls = lefts[i];
        HashSet<Integer>[] rs = rights[j];
        for (int k = ls.length; 2 * k - i + j > res; k--) {
            for (int num : ls[k - 1]) {
                if (rs[k - 1].contains(num)) {
                    res = 2 * k - 1 + j - i;
                    return;
                }
            }
        }
    }

    public void odd(HashSet<Integer>[][] lefts, HashSet<Integer>[][] rights, int[] nums) {
        for (int i = nums.length / 2; 2 * i + 1 > res; i--) {
            getMax(lefts, rights, nums, i, i);
        }
        for (int i = nums.length / 2 + 1; (nums.length - i) * 2 - 1 > res; i++) {
            getMax(lefts, rights, nums, i, i);
        }
    }

    public void even(HashSet<Integer>[][] lefts, HashSet<Integer>[][] rights, int[] nums) {
        for (int i = nums.length / 2; (i + 1) * 2 > res; i--) {
            getMax(lefts, rights, nums, i, i + 1);
        }
        for (int i = nums.length / 2 + 1; (nums.length - i) * 2 > res; i++) {
            getMax(lefts, rights, nums, i, i + 1);
        }
    }
}
