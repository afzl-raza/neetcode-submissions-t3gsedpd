class Solution {
    
    public int search(int[] nums, int target) {
        int n = nums.length;
        int low = 0;
        int high = n-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(nums[mid]==target) return mid;
            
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
        return -1;    
    }
}
