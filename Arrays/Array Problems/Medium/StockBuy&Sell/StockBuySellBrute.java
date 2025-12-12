public class StockBuySellBrute {
    
    public static int buysell(int[] prices) {
        int n = prices.length;

        int maxProfit = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int profit = prices[j] - prices[i];
                maxProfit = Math.max(maxProfit, profit);
            }

        }
        return maxProfit;
    }
 

    public static void main(String[] args) {
        int[] arr = { 2, 1, 14, 3, 13, 21, 24, 53, 12 };
        System.out.println(buysell(arr));
    }

}