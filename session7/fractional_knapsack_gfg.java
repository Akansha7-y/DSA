// FRACTIONAL KNAPSACK PROBLEM

class Solution {

    double fractionalKnapsack(int W, Item arr[], int n) {

        Arrays.sort(arr, (a, b) ->
            Double.compare(
                (double) b.value / b.weight,
                (double) a.value / a.weight
            )
        );

        double ans = 0.0;

        for (int i = 0; i < n; i++) {

            if (arr[i].weight <= W) {

                ans += arr[i].value;
                W -= arr[i].weight;

            } else {

                ans += ((double) arr[i].value /
                        arr[i].weight) * W;

                break;
            }
        }

        return ans;
    }
}