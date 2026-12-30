public class SplitArrayLargestSumOpt {

	public int splitArray(int[] nums, int k) {
        	int low = 0, high = 0;
        	for (int n : nums){
            		low = Math.max(low,n);
            		high += n;
        	}
        	while (low < high){
            		int mid = low+(high-low)/2;
            		if (canSplit(nums,mid,k)){
                		high = mid;
            		} else {
                		low = mid+1;
            		}
        	}
        	return low;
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