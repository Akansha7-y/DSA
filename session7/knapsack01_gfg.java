// 0/1 KNAPSACK PROBLEM

import java.util.*;

class Solution {

    static int knapsack(int W, int val[], int wt[]) {

        int n = val.length;

        // Store ratio, value and weight
        double[][] items = new double[n][3];

        for (int i = 0; i < n; i++) {
            items[i][0] = (double) val[i] / wt[i];
            items[i][1] = val[i];
            items[i][2] = wt[i];
        }

        // Sort by ratio in descending order
        Arrays.sort(items, (a, b) ->
            Double.compare(b[0], a[0])
        );

        int totalProfit = 0;

        for (int i = 0; i < n; i++) {

            int weight = (int) items[i][2];
            int value = (int) items[i][1];

            if (weight <= W) {

                totalProfit += value;
                W -= weight;
            }
        }

        return totalProfit;
    }
}