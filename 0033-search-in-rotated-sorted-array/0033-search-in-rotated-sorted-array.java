class Solution {

public int search(int[] nums, int target) {
    int size = nums.length;

    // Use cases:
    // - Left half is sorted + target might be in left half
    // - Left half is sorted + target might be in right half
    // - Right half is sorted + target might be in right half
    // - Right half is sorted + target might be in left half
    int  low =0;
    int high =size-1;

    while(low <=high ){
      int middle = low +(high -low)/2;

      boolean isLeftHalfSorted = nums[low] <= nums[middle];
      
      if(nums[middle]== target){
        return middle;
      }

      if(isLeftHalfSorted){
        // Left half is sorted
        // Can check the target within range only when the given half is sorted
        boolean isTargetWithinLeftRange = nums[low] <= target && nums[middle] >=target;
        if(isTargetWithinLeftRange){
          // target exists in left half
          high = middle -1;
        }else {
          // Even though left half is sorted.There is no use in searching in this section as
          // the target is not present
          low = middle +1;
        }
      }else{
        // Right half is sorted
        // Can check the target within range only when the given half is sorted
        boolean isTargetWithinRightRange = nums[middle] <= target && target <= nums[high ];
        if(isTargetWithinRightRange){
          // target exists in right half
          low = middle +1;
        }else{
           // Even though right half is sorted.There is no use in searching in this section as
          // the target is not present      
          high = middle-1;
        }
      }
      
    }
    return -1;
  }
}