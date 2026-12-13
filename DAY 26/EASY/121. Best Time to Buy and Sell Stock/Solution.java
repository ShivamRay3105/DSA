class Solution {

    public static void main(String args[]){
        Solution s = new Solution();
        int[] prices = {7,1,5,3,6,4}; 
        System.out.println(s.maxProfit(prices));
    }
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int leastPrice = Integer.MAX_VALUE;
        for(int price : prices){
            if(price<leastPrice) leastPrice = price;
            else{
                maxProfit = Math.max(maxProfit,price-leastPrice);
            }
        }
        return maxProfit;
    }
}