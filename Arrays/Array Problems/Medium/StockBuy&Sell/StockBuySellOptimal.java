public class StockBuySellOptimal {
    public static int buysell(int[] prices) {
        int n = prices.length;
        int minPrice = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < n; i++) {
            int profit = prices[i] - minPrice;
            maxProfit = Math.max(maxProfit, profit);

            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
        }
        return maxProfit;
    }

   public static void main(String[] args) {
        int[] arr = { 2, 1, 14, 3, 13, 21, 24, 53, 12 };
        System.out.println(buysell(arr));
    }

}
