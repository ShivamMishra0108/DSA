package BinarySearchOnAns;

public class KokoEatingBanana {
    public int minEatingSpeed(int[] arr, int h) {
        int max = Integer.MIN_VALUE;
        for(int ele: arr){
            max = Math.max(max,ele);

        }
        int lo = 1, hi=max, speed = max;

        while(lo<= hi){
            int mid = lo + (hi-lo)/2;
            if(hrs(mid,arr)<=h){
                hi= mid-1;
                speed=mid;
            }
            else lo = mid+1;
        }
        return speed;

    }

    private int hrs(int mid, int[] arr) {
        int h = 0;
        for(int ele: arr){
            if(ele%mid==0) h += ele/mid;
            else h += ele/mid+1;
        }
        return h;
    }
}
