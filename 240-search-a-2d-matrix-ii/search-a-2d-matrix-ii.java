class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int r = 0;
        int c = n - 1;

        while (r < m && c >= 0) {
            int current = matrix[r][c];
            if (current == target) {
                return true;
            } else if (current > target) {
                c--;
            } else {
                r++;
            }
        }

        return false;
    }
}