public class MagneticForceBetween2Balls {

	public int maxDistance(int[] position, int m) {
        	Arrays.sort(position);
        	int low = 1;
        	int high = position[position.length-1] - position[0];
        	for (int i=high;i>=low;i--){
            		if (canPut(position,i,m-1)){
                		return i;
            		}
        	}
        	return -1;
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