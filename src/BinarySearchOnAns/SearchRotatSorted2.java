package BinarySearchOnAns;

public class SearchRotatSorted2 {
    public boolean search(int[] nums, int target) {

        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return true;
            }

            if(nums[left] == nums[mid] && nums[mid] == nums[right]){
                left++;
                right--;
                continue;
            }

            if (nums[left] <= nums[mid]) {       // left part of the array is sroted

                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                }
                else {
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

        return false;
    }
}
