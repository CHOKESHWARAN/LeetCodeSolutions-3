class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum=0;
        double a=0;


        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        a=(double)sum/k;
        
        for(int i=k;i<nums.length;i++){
            sum+=nums[i]-nums[i-k];
            a=Math.max(a,(double)sum/k);
        }
        return a;
    }
}