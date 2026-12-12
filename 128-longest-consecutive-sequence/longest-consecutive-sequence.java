class Solution {
    public int longestConsecutive(int[] nums) {
    Set<Integer> set = new HashSet<>();
    for (int x : nums) set.add(x);
    int best = 0;
    for (int n : set) {
        if (set.contains(n - 1)) continue;        
        int cur = n, len = 1;
        while (set.contains(cur + 1)) {          
            cur++;
            len++;
        }
        best = Math.max(best, len);
    }
    return best;
}
}