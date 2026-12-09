class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        Arrays.sort(nums);
        int l=0;
        int r=nums[nums.length-1]-nums[0];
        
        while(l<r){
            int mid=l+(r-l)/2;
            if(cal(nums,k,mid)>=k){
                r=mid;
            }
            else{
                l=mid+1;
            }
        }
        return l;
    }
    public int cal(int[] nums,int k,int mid){
        int j=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
           while (j<nums.length&&nums[j]-nums[i]<=mid) {
         j++;
    }
    count+=j-i-1;
        }
        return count;
    }
}