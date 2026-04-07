package Arrays.Medium;

/**
 * Stock Buy & Sell Solutions
 * Part I — Single Transaction
 *
 * Buy once, sell once. Get maximum profit.
 */

public class BestTimeToBuySellStock_I {

    static void main() {
        int[] prices = {7, 1, 5, 3, 6, 4};
        int result = findBestTimeToBuySellStock_I(prices);
        System.out.println(result);
    }

    private static int findBestTimeToBuySellStock_I(int[] prices) {

        int minPrice = prices[0];
        int maxProfit = 0;
        for (int i = 1; i < prices.length; i++) {

            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else {
                int profit = prices[i] - minPrice;
                maxProfit = Math.max(maxProfit, profit);
            }

        }
        return maxProfit;

    }
}

