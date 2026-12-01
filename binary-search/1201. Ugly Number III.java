/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Ugly Number III using binary search on the answer, inclusion-exclusion counting, and GCD/LCM calculations.
/* "I use binary search over the possible answer range. For each midpoint, I count numbers divisible by at least one of the three divisors using the inclusion-exclusion principle and LCM. 
    This gives a monotonic counting function, allowing binary search to find the smallest value whose count reaches n." */

class Solution {
    private long ab, bc, ac, abc;
    // Euclidean algorithm to calculate GCD.
    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }
    // Calculate LCM using GCD.
    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
    // Count numbers <= x divisible by at least one of a, b, or c.
    private long count(long x, long a, long b, long c) {
        // Count multiples of each individual number.
        long cnt = x / a + x / b + x / c;
        // Subtract numbers counted twice (pairwise intersections).
        cnt -= x / ab;
        cnt -= x / bc;
        cnt -= x / ac;
        // Add back numbers counted three times.
        cnt += x / abc;
        return cnt;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        // Calculate pairwise LCMs.
        ab = lcm(a, b);
        bc = lcm(b, c);
        ac = lcm(a, c);
        // LCM of all three numbers.
        abc = lcm(ab, c);
        // Binary search for the nth ugly number.
        long l = 1, r = 2_000_000_000L, result = r;
        while (l <= r) {
            long mid = l + (r - l) / 2;
            // If at least n valid numbers exist up to mid,
            // search for a smaller answer.
            if (count(mid, a, b, c) >= n) {
                result = mid;
                r = mid - 1;
            } else {
                // Otherwise, search in the larger range.
                l = mid + 1;
            }
        }
        return (int) result;
    }
}

// Time Complexity :- O(log R + log(max(a,b,c)).
// Space Complexity :- O(1).
