class Solution {
    public boolean binarySearch(int[] nums, int left, int right, int target){
        while(left<=right){
            int mid = left+(right-left)/2;
            if(nums[mid]==target) return true;
            else if(nums[mid]>target){
                right = mid-1;
            }
            else{
                left = mid+1;
            }
        }
        return false;
    }
    public boolean search(int[] nums, int target) {
        int n = nums.length;
        int low = 0;
        int high = n-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(nums[mid]==target) return true;
            if(nums[low]==nums[mid] && nums[mid]==nums[high]){
                low++;
                high--;
            }
            else if(nums[low] <= nums[mid]){
                if(nums[low]<=target && target<nums[mid]){
                    //search left
                    high = mid-1;

                }
                else{
                    //search right
                    low = mid+1;

                }
            }
            else{
                if(nums[mid]< target && target<=nums[high]){
                    //search right
                    low = mid+1;
                }
                else{
                    //search left
                    high = mid-1;
                }
            }
        }
        return false;    
    }
}