package DP_Tabulation;

import java.util.Arrays;

public class LongestMountainArray {
    public int longestMountain(int[] arr) {
        int n = arr.length;

        if(n<3)return 0;

        int [] in = new int [n];
        int [] dc = new int [n];

        Arrays.fill(in,1);
        Arrays.fill(dc,1);

        for(int i=1; i<n; i++){
            if(arr[i]>arr[i-1]){
                in[i] = in[i-1]+1;
            }

        }

        for(int i=n-2; i>=0; i--){
            if(arr[i]>arr[i+1])
                dc[i] = dc[i+1]+1;
        }

        int Maxlen = 0;

        for(int i=0; i<n; i++){
            if(in[i]>1 && dc[i]>1)
                Maxlen = Math.max(Maxlen,in[i]+dc[i]-1);
        }
        return Maxlen;
    }
}
