package Arrays.Medium;

/**
 * Part II — Unlimited Transactions
 *
 * Buy and sell as many times as you want.
 *
 * Key Idea: Capture every single upward movement.
 */
public class BestTimeToBuySellStock_II {

    static void main() {
        int[] prices = {7, 1, 5, 3, 6, 4};
        int result = findBestTimeToBuySellStock_II(prices);
        System.out.println(result);
    }

    private static int findBestTimeToBuySellStock_II(int[] prices) {

        int max_profit = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                max_profit += prices[i] - prices[i - 1];
            }
        }
        return max_profit;
    }

}
