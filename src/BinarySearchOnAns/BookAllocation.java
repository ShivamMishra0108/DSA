package BinarySearchOnAns;

public class BookAllocation {
    public int findPages(int[] arr, int k) {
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
    public int fun(int[] arr, int page){
        int st = 1, pageStudent = 0;
        for(int i=0; i<arr.length; i++){
            if(pageStudent +arr[i]<= page){
                pageStudent += arr[i];
            }
            else{
                st++;
                pageStudent=arr[i];
            }
        }
        return st;
    }
}
