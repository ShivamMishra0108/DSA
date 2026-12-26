package BinarySearchOnAns;

public class SearchinRotateSortedArray {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            if (nums[left] <= nums[mid]) {  // left part of array is sorted
                if (nums[left] <= target && target < nums[mid]) {       // target is in left
                    right = mid - 1;
                } else {                        // target is in right
                    left = mid + 1;
                }
            }
            else {        // right part of the array is sroted
                if (nums[mid] < target && target <= nums[right]) { // target is in right part
                    left = mid + 1;
                } else {     // target is in left part
                    right = mid - 1;
                }
            }
        }

        return -1;


    }
}
