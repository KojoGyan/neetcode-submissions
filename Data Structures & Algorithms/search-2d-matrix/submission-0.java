class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
      for(int k=0;k<matrix.length;k++){
                int i = 0;
                        int j = matrix[k].length - 1;

                                while (i <= j) {
                                            int mid = i + (j - i) / 2;

                                                        if (matrix[k][mid] == target) {
                                                                        return true;
                                                                                    } else if (target < matrix[k][mid]) {
                                                                                                    j = mid - 1;
                                                                                                                } else {
                                                                                                                                i = mid + 1;
                                                                                                                                            }
                                                                                                                                                    }
    }        
    return false;                           
    }
}
