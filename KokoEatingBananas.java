public class KokoEatingBananas {

	public int minEatingSpeed(int[] piles, int h) {
        	int low = 1;
        	int high = 0;\
        	for (int pile : piles){
            		high = Math.max(high,pile);
        	}
        	for (int k=low;k<=high;k++){
            		int hours = 0;
            		for (int pile : piles){
                		hours += (pile+k-1)/k;
            		}
            		if (hours <= h){
                		return k;
            		}
        	}
        	return -1;
    	}
}