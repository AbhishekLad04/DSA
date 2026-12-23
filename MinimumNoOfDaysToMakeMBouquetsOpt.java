public class MinimumNoOfDaysToMakeMBouquetsOpt {

	public int minDays(int[] bloomDay, int m, int k) {
        	if (bloomDay.length < m*k) return -1;
        	int low = 1, high = 0;
        	for (int n : bloomDay){
            		high = Math.max(high,n);
        	}   
        	int ans = -1;
        	while (low <= high){
            		int mid = low+(high-low)/2;
            		if (canMake(bloomDay,mid,k,m)) {
                		ans = mid;
                		high = mid-1;
            		}else {
                		low = mid+1;
            		}
        	}
        	return ans;
    	}

    	private boolean canMake(int[] bloomDay,int t,int k,int m){
        	int count = 0;
        	for (int i : bloomDay){
            		if (i <= t){
                		count++;
                		if (count == k){
                    			m--;
                    			count = 0;
                		}
            		}else {
                		count = 0;
            		}
        	}
        	return  m <= 0;
    	}
}