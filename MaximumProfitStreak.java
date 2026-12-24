
public class MaximumProfitStreak {
    public static void main(String[] args) {

        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5};

        int currentSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            // Continue streak or start new streak
            currentSum = Math.max(arr[i], currentSum + arr[i]);

            // Update maximum sum
            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println("Maximum Profit Streak: " + maxSum + " hundreds");
    }
}
