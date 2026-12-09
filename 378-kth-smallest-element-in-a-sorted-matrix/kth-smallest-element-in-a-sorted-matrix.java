class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int a=matrix.length;
        int b=matrix[0].length;
         int[] arr = new int[a * b];

        int c=0;
        for(int i=0;i<a;i++){
            for(int j=0;j<b;j++){
                arr[c]=matrix[i][j];
                c++;
            }
        } Arrays.sort(arr);

        return arr[k-1];
    }
}