
class Solution {

    // Step 1: Find the index of the minimum element (pivot)
    public int findPivot(int[] nums) {
        int low = 0;
        int high = nums.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] < nums[high]) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    // Step 2: Standard Binary Search
    public int binarySearch(int[] nums, int left, int right, int target) {
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return -1;
    }

    // Step 3: Search using pivot
    public int search(int[] nums, int target) {
        int n = nums.length;
        int pivot = findPivot(nums);

        // Array is not rotated
        if (pivot == 0) {
            return binarySearch(nums, 0, n - 1, target);
        }

        // Target belongs to the left sorted half
        if (target >= nums[0] && target <= nums[pivot - 1]) {
            return binarySearch(nums, 0, pivot - 1, target);
        }

        // Target belongs to the right sorted half
        return binarySearch(nums, pivot, n - 1, target);
    }
}

