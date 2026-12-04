class Solution {
    public int maxArea(int[] height) {
        int n= height.length;
        int lp=0, rp=n-1;
        int w,ht,maxWater=0,currWater;
        while(lp<rp){
            w = rp-lp;
            ht=Math.min(height[lp],height[rp]);
            currWater = w *ht;
            maxWater = Math.max(maxWater,currWater);
            if(height[lp]<height[rp])
            lp++;
            else
            rp--;
        }
        return maxWater;
    }
}