/*
 * Problem: 4136. Minimum Operations to Make Array Palindromic
 * Difficulty: Medium
 * Link: https://leetcode.com/problems/minimum-operations-to-make-array-palindromic/
 * Language: javascript
 * Date: 2026-12-08
 */

/**
 * @param {number[]} nums
 * @return {number}
 */
var minOperations = function (nums) {
    const mp = new Map();
    const arr = [];
    for (let num of nums) {
        if (mp.has(num)) {
            arr.push(mp.get(num));
        } else {
            arr.push(mp.size);
            mp.set(num, mp.size);
        }
    }
    const links = Array(mp.size);
    for (let i = 0; i < links.length; i++) {
        links[i] = i;
    }
    let l = 0;
    let r = arr.length - 1;
    while (l < r) {
        if (arr[l] != arr[r]) {
            const a = find(links, arr[l]);
            const b = find(links, arr[r]);
            if (a != b)
                links[a] = b;
        }
        l++;
        r--;
    }
    let res = 0;
    for (let i = 0; i < links.length; i++) {
        if (links[i] != i)
            res++;
    }
    return res;
};

var find = (links, i) => {
    if (links[i] != i) links[i] = find(links, links[i]);
    return links[i];
};
