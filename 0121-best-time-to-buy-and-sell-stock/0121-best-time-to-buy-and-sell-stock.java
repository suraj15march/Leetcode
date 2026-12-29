class Solution {
    public int maxProfit(int[] prices) {
        int buyingPrice = prices[0];
        int profit = 0;
        for(int price: prices){
            profit = Math.max(profit, price-buyingPrice);
            buyingPrice = Math.min(buyingPrice, price);
        }
        return profit;
    }
}