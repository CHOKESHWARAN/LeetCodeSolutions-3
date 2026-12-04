public class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        int c = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < n - 2; i++) {
            int l = i + 1;
            int right = n - 1;

            while (l < right) {
                int cs = nums[i] + nums[l] + nums[right];
                int cst=cs-target;
                int ct=c-target;

                if (Math.abs(cs - target) < Math.abs(c - target)) {
                    c = cs;
                }

                if (cs < target) {
                    l++;
                } else if (cs > target) {
                    right--;
                } else {
                   
                    return cs;
                }
            }
        }

        return c;
    }
}