class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l=0;
        int r=0;
        int s=Integer.MAX_VALUE;

        for (int right=0;right<nums.length;right++) {
            r+=nums[right];

            while (r>=target) {
                s=Math.min(s,right-l+1);
                r-=nums[l];
                l++;
            }
        }

        return s==Integer.MAX_VALUE?0:s;
    }
}

 