class Solution {
    public int search(int[] nums, int target) {

        int left=0;
        int right=nums.length-1;

        while(left <= right){
            int mid =(left+right)/2;
            if (nums[mid]>target){
                if(nums[right]>target && nums[right]>nums[mid]){
                    right=mid-1;
                }
                else if (nums[right]<target && nums[mid]>nums[left])
                        right=mid-1;
                else
                left=mid+1;
            }
             else if (nums[mid]<target){
                    if(nums[left]>nums[mid] && nums[right]<target){
                        right=mid-1;
                    }
                    else left=mid+1;
                }
            if (target==nums[mid]) return mid;
        }

        return -1;
        
        
    }
}
