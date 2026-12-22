public class MinimumNoOfDaysToMakeMBouquets {

	public int minDays(int[] bloomDay, int m, int k) {
        	if (bloomDay.length < m*k) return -1;
        	int low = 1, high = 0;
        	for (int n : bloomDay){
            		high = Math.max(high,n);
        	}   
        	for (int i=low;i<=high;i++){
            		if (canMake(bloomDay,i,k,m)) {
                		return i;
            		}
        	}
        	return -1;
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