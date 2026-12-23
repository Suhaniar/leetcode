import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> counts = new HashMap<>();

        for (char c : s.toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        int distinct = counts.size();
        if (distinct <= k) {
            return 0;
        }

        int[] frequencies = new int[distinct];
        int i = 0;
        for (int count : counts.values()) {
            frequencies[i++] = count;
        }

        Arrays.sort(frequencies);

        int deletions = 0;
        for (i = 0; i < distinct - k; i++) {
            deletions += frequencies[i];
        }

        return deletions;
    }
}