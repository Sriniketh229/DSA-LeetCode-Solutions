class Solution {
    public int maxProfit(int[] prices) {
     int mp=0,bestbuy=prices[0];
     int n = prices.length;
     for(int i=0;i<n;i++){
        if(prices[i]>bestbuy)
        mp=Math.max(mp,prices[i]-bestbuy);
        bestbuy=Math.min(bestbuy,prices[i]);
     }  
     return mp; 
    }
}