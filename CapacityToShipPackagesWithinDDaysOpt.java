public class CapacityToShipPackagesWithinDDaysOpt {

	public int shipWithinDays(int[] weights, int days) {
        	int max = 0, sum = 0;
        	for (int n : weights){
            		max = Math.max(max,n);
            		sum += n;
        	} 
        	int ans = sum;
        	while (max <= sum){
            		int mid = max+(sum-max)/2;
            		int count = canShip(weights,mid);
            		if (count <= days){
                		ans = mid;
                		sum = mid-1;
            		} else {
                		max = mid+1;
            		}
        	}
        	return ans;
    	}

    	private int canShip(int[] weights,int k){
        	int count = 1, sum = 0;
        	for (int n : weights){
           		sum += n;
            		if (sum > k){
                		count++;
                		sum = n;
            		}
        	}
        	return count;
    	}
}