/*********************************************** JAVA **************************************************/

// Optimal Solution - Solve Bulb Switcher using the perfect-square divisor observation and square-root counting.
/* "The key observation is that each bulb is toggled once for every divisor of its position. Divisors normally occur in pairs, resulting in an even number of toggles, so the bulb ends OFF. 
    Perfect squares have one unpaired divisor, their square root, resulting in an odd number of toggles. Therefore, only perfect-square positions remain ON, and the answer is floor of the square root of n." */

class Solution {
    public int bulbSwitch(int n) {
        // Initialize i to 0
        int i = 0;
        // Keep incrementing i while its square is less than or equal to n
        while (i * i <= n) {
            i++;
        }
        // Return the largest integer whose square is <= n
        return i - 1;
    }
}

public int bulbSwitch(int n) {
    return (int) Math.sqrt(n);
}

// Time Complexity :- O(Under root of n).
// Space Complexity :- O(1).
