class Solution {
    public int peakIndexInMountainArray(int[] arr) {
       int n = arr.length;
       int st =1,end = n-2;
       while(st<=end){
        int mid = st + (end - st)/2;
        // check whether mid is peak index 
        if(arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1])
        return mid;
        // if above condition fails check where mid lies (either on increasing side or decreasing side)
        else if(arr[mid-1]<arr[mid])
        st = mid+1;
        else
        end = mid -1;
       } 
       return -1;
    }
}