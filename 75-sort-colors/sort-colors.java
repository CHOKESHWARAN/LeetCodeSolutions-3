
class Solution {
    public void sortColors(int[] n) {
    int l=0;
    int h=n.length-1;
    int m=0;
     while(m<=h){
      if(n[m]==0){
        int t=n[l];
        n[l]=n[m];
        n[m]=t;
        l++;
        m++;

       }
       else if(n[m]==1)
        m++;
       else{
        int t1=n[m];
        n[m]=n[h];
        n[h]=t1;
        h--;
       }
    }
}
}