public class AlternateSolution {
    public static void main(String[] args) {
        AlternateSolution as = new AlternateSolution();
        int[] prices = {7,1,5,3,6,4};
        System.out.println(as.maxProfit(prices));
    }
    public int maxProfit(int[] prices){
        int maxProfit = 0;
        int buy = prices[0];
        for(int i = 1; i < prices.length; i++){
            if(buy>prices[i]) buy = prices[i];
            maxProfit = Math.max(maxProfit,prices[i]-buy);
        }
        return maxProfit;
    }   
}
