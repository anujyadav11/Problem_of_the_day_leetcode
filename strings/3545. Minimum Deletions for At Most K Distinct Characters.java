/*********************************************** JAVA **************************************************/

// Optimal Solution - Solve minimum deletions for at most K distinct characters using frequency counting and greedy sorting
/* "I count the frequency of every lowercase character and sort the frequency array in ascending order. 
    My greedy approach is to remove the least frequent characters first, minimizing the total number of deletions while keeping at most k distinct characters." */

class Solution {
    public int minDeletion(String s, int k) {
        int count[] = new int[26];
        // Count the frequency of each lowercase character
        for (char ch : s.toCharArray()) {
            count[ch - 'a']++;
        }
        // Sort frequencies in ascending order
        Arrays.sort(count);
        int del = 0;
        // Add frequencies of the smallest 26-k entries
        for (int i = 0; i < 26 - k; i++) {
            del += count[i];
        }
        return del;
    }
}


// Time Complexity :- O(n + log26).
// Space Complexity :- O(1).
