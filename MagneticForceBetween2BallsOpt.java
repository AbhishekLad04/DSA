public class MagneticForceBetween2BallsOpt {

	public int maxDistance(int[] position, int m) {
        	Arrays.sort(position);
        	int low = 1;
        	int high = position[position.length-1] - position[0];
        	while (low <= high){
            		int mid = low+(high-low)/2;
            		if (canPut(position,mid,m-1)){
                		low = mid+1;
            		}else {
                		high = mid-1;
            		}
        	}
        	return high;
    	}

    	private boolean canPut(int[] position,int k,int m){
        	int last = position[0];
        	for (int i=1;i<position.length;i++){
            		if (position[i]-last >= k){
                		m--;
                		last = position[i];
                		if (m == 0) return true;
            		}
        	}
    	    	return false;
    	}
}