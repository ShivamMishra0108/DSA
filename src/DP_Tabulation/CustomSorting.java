package DP_Tabulation;
import java.util.*;

public class CustomSorting {
    public static void main(String[] args) {
        Integer [] arr = {3,2,1,4,5,7,9};
        Arrays.sort(arr, (a, b) -> Integer.compare(b,a));

        Arrays.sort(arr, (a, b) -> b-a);

        Arrays.sort(arr, Comparator.comparingInt(a -> a));

        Arrays.sort(arr, Comparator.comparingInt(Math::abs));
    }
}
