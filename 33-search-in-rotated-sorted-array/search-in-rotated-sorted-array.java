class Solution {
    public int search(int[] nums, int tar) {
        int n = nums.length;
        int st = 0,end = n-1;
        while(st<=end){
            int mid = st+ (end-st)/2;
            if(nums[mid]==tar)
            return mid;
            // check whether the left half is sorted or not
            if(nums[st]<=nums[mid]){
                //apply binary search on left half
                if(nums[st]<=tar&&tar<=nums[mid])
                end= mid-1;
                else
                st = mid+1;
            }else{
                if(nums[mid]<=tar&&tar<=nums[end])
                st = mid+1;
                else
                end = mid-1;
            }
        }
        return -1;
    }
}