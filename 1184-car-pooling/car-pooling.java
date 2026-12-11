class Solution {
    public boolean carPooling(int[][] trip, int capacity) {
     int[] diff=new int[1001];
     for(int i=0;i<trip.length;i++){
        int pas=trip[i][0];
        int from=trip[i][1];
        int to=trip[i][2];
        diff[from]+=pas;
        diff[to]-=pas;
     }   
     int s=0;
     for(int i=0;i<diff.length;i++){
        s+=diff[i];
        if(s>capacity){
            return false;
        }


     }
     return true;

    }
}