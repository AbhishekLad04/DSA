public class SplitArrayLargestSum {

	public int splitArray(int[] nums, int k) {
        	int low = 0, high = 0;
        	for (int n : nums){
            		low = Math.max(low,n);
            		high += n;
        	}
        	for (int i=low;i<=high;i++){
            		if (canSplit(nums,i,k)){
                		return i;
            		}
        	}
        	return -1;
    	}

    	private boolean canSplit(int[] arr,int subArraySum,int k){
        	int sum = 0;
        	int parts = 1;
        	for (int n : arr){
            		if (sum + n <= subArraySum){
                		sum += n;
            		} else {
                		sum = n;
                		parts++;
            		}
        	}
        	return parts <= k;
    	}
}