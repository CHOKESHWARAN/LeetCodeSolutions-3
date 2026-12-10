class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (p.length() > s.length()) {
            return result;
        }

        int[] pFreq = new int[26];
        int[] winFreq = new int[26];

        for (int i = 0; i < p.length(); i++) {
            pFreq[p.charAt(i) - 'a']++;
        }

        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (pFreq[i] == winFreq[i]) {
                matches++;
            }
        }

        int left = 0;
        int windowSize = p.length();

        for (int right = 0; right < s.length(); right++) { 
            int rIdx = s.charAt(right) - 'a';
            if (winFreq[rIdx] == pFreq[rIdx]) {
                matches--;
            }
            winFreq[rIdx]++;
            if (winFreq[rIdx] == pFreq[rIdx]) {
                matches++;
            } 
            if (right - left + 1 > windowSize) {
                int lIdx = s.charAt(left) - 'a';
                if (winFreq[lIdx] == pFreq[lIdx]) {
                    matches--;
                }
                winFreq[lIdx]--;
                if (winFreq[lIdx] == pFreq[lIdx]) {
                    matches++;
                }
                left++;
            } 
            if (matches == 26) {
                result.add(left);
            }
        }

        return result;
    }
}