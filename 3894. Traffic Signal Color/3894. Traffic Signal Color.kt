/*
 * Problem: 3894. Traffic Signal Color
 * Difficulty: Easy
 * Link: https://leetcode.com/problems/traffic-signal-color/?envType=daily-question&envId=2026-12-27
 * Language: kotlin
 * Date: 2026-12-27
 */

class Solution {
    fun trafficSignal(timer: Int): String {
        if (timer==0) return "Green";
        if (timer==30) return "Orange";
        if (timer>30&&timer<=90) return "Red";
        return "Invalid";
    }
}
