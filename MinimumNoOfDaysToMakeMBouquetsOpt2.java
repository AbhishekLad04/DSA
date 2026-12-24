public class MinimumNoOfDaysToMakeMBouquetsOpt2 {

	public int minDays(int[] bloomDay, int m, int k) {
        	if (bloomDay.length < (long)m*k) return -1;
        	int low = Integer.MAX_VALUE, high = Integer.MIN_VALUE;
        	for (int n : bloomDay){
            		low = Math.min(low,n);
            		high = Math.max(high,n);
        	}   
        	while (low < high){
            		int mid = low+(high-low)/2;
            		if (canMake(bloomDay,mid,k,m)) {
                		high = mid;
            		}else {
                		low = mid+1;
            		}
        	}
        	return low;
    	}

    	private boolean canMake(int[] bloomDay,int t,int k,int m){
        	int flower = 0;
        	int bouquet = 0;
        	for (int i : bloomDay){
            		if (i <= t){
                		flower++;
                		if (flower == k){
                			bouquet++;
                   			flower = 0;
                    			if (bouquet == m) return true;
                		}
            		}else {
                		flower = 0;
            		}
        	}
        	return  false;
    	}
}