
import java.util.*;

class Solution {
    public long minTime(int[] times) {
        Arrays.sort(times);

        int n = times.length;

        if (n == 1) return times[0];
        if (n == 2) return times[1];
        if (n == 3) {
            return (long)times[0] + times[1] + times[2];
        }

        long[] dp = new long[n + 1];

        dp[1] = times[0];
        dp[2] = times[1];
        dp[3] = (long)times[0] + times[1] + times[2];

        for (int i = 4; i <= n; i++) {

            long option1 = dp[i - 1]
                    + times[0] + times[i - 1];

            long option2 = dp[i - 2]
                    + times[0] + 2L * times[1]
                    + times[i - 1];

            dp[i] = Math.min(option1, option2);
        }

        return dp[n];
    }
}
