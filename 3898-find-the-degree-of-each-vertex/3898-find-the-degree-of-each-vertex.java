class Solution {
    public int[] findDegrees(int[][] matrix) {
        int n = matrix.length;
        int[] degree = new int[n];
        for(int i =0; i<n; i++){
            int temp =0;
            for(int j=0; j<n; j++){
                temp+=matrix[i][j];  
            }
            degree[i]=temp;
        }
        return degree;
    }
}