
class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
    int[] cnt = new int[nums.length + 1];
    cnt[0] = 1;              
    int odd = 0, res = 0;
    for (int x : nums) {
        odd += x & 1;        
        if (odd >= k) res += cnt[odd - k];    
        cnt[odd]++;
    }
    return res;
}}