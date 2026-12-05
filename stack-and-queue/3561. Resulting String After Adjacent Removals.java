/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Resulting String After Adjacent Removals using a stack and greedy character cancellation in O(n) time.
/* "I use a stack to process characters from left to right. For each character, I compare it with the stack's top. 
    If they are consecutive alphabetically, including the circular a-z pair, I remove both; otherwise, I push the current character. This efficiently handles cascading removals." */

class Solution {
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            // Check whether the stack has a previous character.
            if (!st.isEmpty()) {
                // Calculate the absolute difference between adjacent characters.
                int diff = Math.abs(s.charAt(i) - st.peek());
                // Remove consecutive alphabetical characters, including a-z.
                if (diff == 1 || diff == 25) {
                    st.pop();
                    continue;
                }
            }
            // Push the current character if no removal occurs.
            st.push(s.charAt(i));
        }
        // Convert the remaining stack characters into a string.
        StringBuilder res = new StringBuilder();
        for (char ch : st) {
            res.append(ch);
        }
        return res.toString();
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(n).
