package Arrays;

import java.util.Arrays;

public class mergeSort {
    public static void main(String[] args) {

        int[] arr = {5, 6, 8, 7, 4, 3, 5, 7, 8, 4, 3};

        mergesort(arr);

        System.out.println(Arrays.toString(arr));

    }

    private static void mergesort(int[] arr) {

        int n = arr.length;
        if(n ==1)return;
        int [] a = new int[n/2];
        int [] b = new int[n-n/2];
        int idx = 0;

        for(int i=0; i<a.length; i++)a[i] = arr[idx++];
        for(int i=0; i<b.length; i++)b[i] = arr[idx++];

        mergesort(a);
        mergesort(b);

        merge(arr,a,b);

    }

    private static void merge(int[] arr, int[]a, int[]b) {
        int i=0;
        int j=0;
        int idx = 0;

        while(i<a.length && j<b.length){
            if(b[j]<a[i])arr[idx++] = b[j++];
            else arr[idx++] = a[i++];
        }

        while(i != a.length)arr[idx++] = a[i++];
        while(j != b.length)arr[idx++] = b[j++];
    }
}
