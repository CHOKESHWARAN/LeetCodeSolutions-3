class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] s1Freq = new int[26];
        int[] winFreq = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            s1Freq[s1.charAt(i) - 'a']++;
        }

        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (s1Freq[i] == winFreq[i]) {
                matches++;
            }
        }

        int left = 0;
        int windowSize = s1.length();

        for (int right = 0; right < s2.length(); right++) { 
            int rIdx = s2.charAt(right) - 'a';
            if (winFreq[rIdx] == s1Freq[rIdx]) {
                matches--;
            }
            winFreq[rIdx]++;
            if (winFreq[rIdx] == s1Freq[rIdx]) {
                matches++;
            }
 
            if (right - left + 1 > windowSize) {
                int lIdx = s2.charAt(left) - 'a';
                if (winFreq[lIdx] == s1Freq[lIdx]) {
                    matches--;
                }
                winFreq[lIdx]--;
                if (winFreq[lIdx] == s1Freq[lIdx]) {
                    matches++;
                }
                left++;
            }
 
            if (matches == 26) {
                return true;
            }
        }

        return false;
    }
}