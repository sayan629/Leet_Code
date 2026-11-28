import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] freq = new int[n + 1];

        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        // Count free-item opportunities for each factor
        int[] free = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += i) {
                free[i] += freq[j];
            }
            free[i]--;
        }

        // Sort items by price
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long remaining = budget;
        long purchased = 0;

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            // No advantage when premium price exceeds 2 * minPrice
            if (price > 2L * minPrice) {
                break;
            }

            // Maximum affordable premium purchases
            long count = Math.min(
                (long) free[factor],
                remaining / price
            );

            purchased += count * 2;
            remaining -= count * price;
        }

        // Use remaining budget for regular purchases
        purchased += remaining / minPrice;

        return (int) purchased;
    }
}