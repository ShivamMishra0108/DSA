package BinarySearchOnAns;

public class SmallestDivisor {
    public int smallestDivisor(int[] arr, int k) {
        int max = Integer.MIN_VALUE;
        for(int ele: arr){
            max= Math.max(max,ele);
        }

        int lo=1, hi=max, ans=max;

        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(div(mid,arr)<=k){
                hi = mid-1;
                ans = mid;
            }
            else lo =mid+1;
        }
        return ans;
    }

    public int div(int divisor, int[] arr){
        int res = 0;
        for(int ele: arr){
            if(ele%divisor==0)res += ele/divisor;
            else res += ele/divisor+1;
        }
        return res;
    }
}
