package BinarySearchOnAns;

public class SplitArray {
    public int splitArray(int[] arr, int k) {
        if(k > arr.length) return -1;

        int max = Integer.MIN_VALUE, sum=0;

        for(int ele: arr){
            max = Math.max(max,ele);
            sum += ele;
        }

        int lo=max, hi=sum;

        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(fun(arr,mid)>k) lo = mid+1;
            else hi = mid-1;

        }
        return lo;

    }
    public int fun(int[] arr, int sum){
        int pt = 1, ptSum = 0;
        for(int i=0; i<arr.length; i++){
            if(ptSum +arr[i]<= sum){
                ptSum += arr[i];
            }
            else{
                pt++;
                ptSum=arr[i];
            }
        }
        return pt;

    }
}
