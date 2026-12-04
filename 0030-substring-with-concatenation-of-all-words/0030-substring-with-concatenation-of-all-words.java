import java.util.*;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {

        List<Integer> result = new ArrayList<>();

        int wordLen = words[0].length();
        int wordCount = words.length;
        int totalLen = wordLen * wordCount;

        if (s.length() < totalLen) {
            return result;
        }

        // Store the frequency of each word
        Map<String, Integer> required = new HashMap<>();

        for (String word : words) {
            required.put(word, required.getOrDefault(word, 0) + 1);
        }

        // Try every possible starting offset
        for (int i = 0; i < wordLen; i++) {

            int left = i;
            int count = 0;

            Map<String, Integer> window = new HashMap<>();

            for (int right = i; right + wordLen <= s.length(); right += wordLen) {

                String current = s.substring(right, right + wordLen);

                if (required.containsKey(current)) {

                    window.put(current, window.getOrDefault(current, 0) + 1);
                    count++;

                    // Remove extra occurrences
                    while (window.get(current) > required.get(current)) {

                        String leftWord = s.substring(left, left + wordLen);

                        window.put(leftWord, window.get(leftWord) - 1);

                        left += wordLen;
                        count--;
                    }

                    // All words are found
                    if (count == wordCount) {
                        result.add(left);

                        String leftWord = s.substring(left, left + wordLen);

                        window.put(leftWord, window.get(leftWord) - 1);

                        left += wordLen;
                        count--;
                    }

                } else {
                    // Invalid word: reset the window
                    window.clear();
                    count = 0;
                    left = right + wordLen;
                }
            }
        }

        return result;
    }
}