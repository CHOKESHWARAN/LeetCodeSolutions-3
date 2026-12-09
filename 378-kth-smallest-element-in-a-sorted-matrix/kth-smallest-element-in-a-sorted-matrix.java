class Solution {
    public int kthSmallest(int[][] matrix, int k) {

     int l=matrix[0][0];
        int r=matrix[matrix.length-1][matrix.length-1];
        int c=0;
        while(l<r){
            int mid=l+(r-l)/2;
            int val=count(matrix,mid);
            if(val<k){
                l=mid+1;
            }
            else{
                r=mid;
            }

        }   
        return l;
    }
    public int count(int[][] mat,int mid){
        int i=mat.length-1;
        int j=0;
        int c=0;
        while(i>=0 && j<mat.length){
            if(mat[i][j]>mid){
                i--;
            }
            else{
                c+=i+1;
                j++;
            }
        }
        return c;
    }
}
//         int a=matrix.length;
//         int b=matrix[0].length;
//          int[] arr = new int[a * b];

//         int c=0;
//         for(int i=0;i<a;i++){
//             for(int j=0;j<b;j++){
//                 arr[c]=matrix[i][j];
//                 c++;
//             }
//         } Arrays.sort(arr);

//         return arr[k-1];
//     }
// }