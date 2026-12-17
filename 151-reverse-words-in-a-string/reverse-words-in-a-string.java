
class Solution {
    public String reverseWords(String s) {

        // Step 1: Remove leading and trailing spaces
        s = s.trim();

        // Step 2: Split into words
        String[] words = s.split("\\s+");

        // Step 3: Build the reversed string
        StringBuilder result = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {

            result.append(words[i]);

            // Add space between words
            if (i != 0) {
                result.append(" ");
            }
        }

        return result.toString();
    }
}
    