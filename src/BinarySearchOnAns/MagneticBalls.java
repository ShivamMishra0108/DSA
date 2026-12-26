package BinarySearchOnAns;
import java.util.*;

public class MagneticBalls {
    public int maxDistance(int[] arr, int k) {
        Arrays.sort(arr);
        int n=arr.length;
        // code
        int lo =0, hi = arr[n-1]-arr[0], ans=0;

        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(canWePlace(arr,mid,k)){
                ans = mid;
                lo = mid+1;
            }
            else hi = mid-1;
        }
        return ans;
    }
    public boolean canWePlace(int [] arr, int dist, int k){
        int count=1, lastC = arr[0];

        for(int i=1; i<arr.length; i++){
            if(arr[i]-lastC>=dist){
                count++;
                lastC = arr[i];
            }
        }
        if(count>=k)return true;
        return false;

    }
}
