class Solution {
    public char nextGreatestLetter(char[] le, char t) {
        int l=0;
        int r=le.length-1;
        char ans=le[0];
        while(l<=r){
            int m=l+(r-l)/2;
            if(le[m]>t){
                ans=le[m];
                r=m-1;}
            else{
                l=m+1;
            }
            }
        
        return ans;
    }
}