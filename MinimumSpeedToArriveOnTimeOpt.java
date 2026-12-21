public class MinimumSpeedToArriveOnTimeOpt {

	public int minSpeedOnTime(int[] dist, double hour) {
        	int low = 1,high = 0;
        	int ans = -1;
        	for (int n : dist){
            		high = Math.max(high,n);
        	}
        	if (hour < dist.length) high = Math.max(high,10000000);
        	while (low <= high){
            		int mid = low+(high-low)/2;
            		if (canReach(dist,mid,hour)){
                		ans = mid;
                		high = mid-1;
            		} else {
                		low = mid+1;
            		}
        	}
        	return ans;
    	}

    	private boolean canReach(int[] dist,int k,double hour){
        	double can = 0, hours = 0;
        	for (int n=0;n<dist.length-1;n++){
            		hours += (dist[n]+k-1)/k;
        	}
        	can = hours + ((double) dist[dist.length-1]/k);
        	return can <= hour;
    	}
}