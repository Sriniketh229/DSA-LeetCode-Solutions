class Solution {
    public int search(int[] nums, int tar) {
        int n = nums.length;
        int st =0, end=n-1;
        while(st<=end){
           int mid = st+ (end-st)/2;
            if(tar<nums[mid])
            end = mid-1;
            else if(tar>nums[mid])
            st = mid +1;
            else
            return mid;
        }
        return -1;
    }
}