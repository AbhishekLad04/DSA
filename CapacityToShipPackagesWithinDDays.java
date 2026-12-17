public class CapacityToShipPackagesWithinDDays {

	public int shipWithinDays(int[] weights, int days) {
       		int max = 0, sum = 0;
       		for (int n : weights){
            		max = Math.max(max,n);
            		sum += n;
       		} 

       		for (int i=max;i<=sum;i++){
            		if (canShip(weights,i,days)){
                		return i;
            		}
       		}
       		return -1;
    	}

    	private boolean canShip(int[] weights,int k,int days){
        	int count = 1, sum = 0;
        	for (int n : weights){
            		sum += n;
            		if (sum > k){
                		count++;
                		sum = n;
            		}
        	}
        	if (count <= days) return true;
        	return false;
    	}
}