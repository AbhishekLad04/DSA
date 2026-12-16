public class KokoEatingBananasOpt {

	public int minEatingSpeed(int[] piles, int h) {
        	int low = 1;
        	int high = 0;
        	for (int pile : piles){
            		high = Math.max(high,pile);
        	}
        	int ans = high;
        	while (low <= high){
            		int mid = low+(high-low)/2;
            		if (minimumBananas(piles,h,mid)) {
                		high = mid-1;
                		ans = mid;
            		} else {
                		low = mid+1;
            		}
        	}
        	return ans;
    	}

    	private boolean minimumBananas(int[] piles,int h, int k){
        	long hours = 0;
        	for (int pile : piles){
            		hours += (pile+k-1)/k;
        	}
        	return hours <= h;
    	}
}
