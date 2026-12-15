public class KthSmallestElementInSortedMatrixOpt {

	public int kthSmallest(int[][] matrix, int k) {
        	int m = matrix.length, n = matrix[0].length;
        	int low = matrix[0][0];
        	int high = matrix[m-1][n-1];
        	while (low <= high){
            		int mid = low+(high-low)/2;
            		int count = countLessEqual(matrix,mid);
            		if (count < k) low = mid+1;
            		else high = mid-1;
        	}
        	return low;
    	}

    	private int countLessEqual(int[][] matrix,int i){
        	int row = matrix.length-1;
        	int col = 0;
        	int count = 0;
        	while (row >= 0 && col < matrix[0].length){
            		if (matrix[row][col] <= i){
                		count += row+1;
                		col++;
            		} else {
                		row--;
            		}
        	}
        	return count;
    	}
}