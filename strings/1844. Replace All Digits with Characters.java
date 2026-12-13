/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved LeetCode 1844 using character shifting and array traversal in O(n) time and O(n) space.\
/* "I used a character array to modify the string in place. Since digits appear at odd indices, I iterate with a step of two, 
    convert each digit to an integer, and shift the preceding character using ASCII arithmetic. This gives O(n) time complexity." */

class Solution {
    public String replaceDigits(String s) {
        // Convert the string into a character array so we can modify it.
        char[] arr = s.toCharArray();
        // Process digits at odd indices: 1, 3, 5, ...
        for (int i = 1; i < arr.length; i += 2) {
            // Get the character immediately before the digit.
            char prevChar = arr[i - 1];
            // Convert the digit character into its integer value.
            int digit = arr[i] - '0';
            // Shift the previous character forward by the digit value.
            char shift = (char)(prevChar + digit);
            // Replace the digit with the shifted character.
            arr[i] = shift;
        }
        // Convert the modified character array back into a string.
        return String.valueOf(arr);
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(n).
