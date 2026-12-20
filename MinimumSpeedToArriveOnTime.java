public class MinimumSpeedToArriveOnTime {

	public int minSpeedOnTime(int[] dist, double hour) {
        	int low = 1,high = 10000000;
        	for (int i=low;i<=high;i++){
            		if (canReach(dist,i,hour)){
                		return i;
            		}
        	}
        	return -1;
    	}

    	private boolean canReach(int[] dist,int k,double hour){
        	double can = 0;
        	for (int n=0;n<dist.length;n++){
            		double hours = (double) dist[n]/k;
            		if (n < dist.length-1){
                		can += Math.ceil(hours);
           		} else {
                		can += hours;
            		}
        	}
        	return can <= hour;
    	}
}