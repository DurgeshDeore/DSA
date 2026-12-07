class Solution {
    public int countSquares(int[][] matrix) {
        int n = matrix.length, m = matrix[0].length;
        int total_sqr = 0;

        for(int i=0; i<n; i++) total_sqr = (matrix[i][0] == 1)? total_sqr += 1: total_sqr;
        for(int j=1; j<m; j++) total_sqr = (matrix[0][j] == 1)? total_sqr += 1: total_sqr;

        for(int i=1; i<n; i++){
            for(int j=1; j<m; j++){
                if(matrix[i][j] == 1) {
                    matrix[i][j] = 1 + Math.min(matrix[i-1][j-1], Math.min(matrix[i-1][j], matrix[i][j-1]));
                    total_sqr += matrix[i][j];
                }
            }
        }

        return total_sqr;
    }
}
