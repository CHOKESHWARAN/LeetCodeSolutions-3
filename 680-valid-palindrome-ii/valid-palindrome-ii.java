class Solution {
    public boolean validPalindrome(String s) {
        int l = s.length() - 1;
        int a = 0;

        while (a < l) {
            if (s.charAt(a) != s.charAt(l)) {
                return isPalindrome(s, a + 1, l) || isPalindrome(s, a, l - 1);
            }
            a++;
            l--;
        }

        return true;
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}