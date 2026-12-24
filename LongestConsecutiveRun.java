
import java.util.Arrays;

public class LongestConsecutiveRun {
    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2};

        Arrays.sort(arr);

        int count = 1;
        int longest = 1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] == arr[i - 1]) {
                continue;
            }

            if (arr[i] == arr[i - 1] + 1) {
                count++;
            } else {
                count = 1;
            }

            longest = Math.max(longest, count);
        }

        System.out.println("Longest Consecutive Run Length: " + longest);
    }
}

