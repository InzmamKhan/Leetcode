import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxF = 0;
        for (int[] it : items) maxF = Math.max(maxF, it[0]);

        int[] cnt = new int[maxF + 1];
        for (int[] it : items) cnt[it[0]]++;

        int[] mult = new int[maxF + 1];
        for (int f = 1; f <= maxF; f++) {
            if (cnt[f] == 0) continue;
            int s = 0;
            for (int m = f; m <= maxF; m += f) s += cnt[m];
            mult[f] = s;
        }

        int[][] arr = new int[n][2];
        long minPrice = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            arr[i][0] = items[i][1];
            arr[i][1] = mult[items[i][0]] - 1;
            minPrice = Math.min(minPrice, items[i][1]);
        }
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        long rem = budget;
        long pairs = 0;
        for (int i = 0; i < n; i++) {
            long p = arr[i][0];
            long d = arr[i][1];
            if (p > 2 * minPrice) break;
            if (d == 0) continue;
            long t = Math.min(d, rem / p);
            pairs += t;
            rem -= t * p;
            if (t < d) break;
        }

        long extra = rem / minPrice;
        return (int) (2 * pairs + extra);
    }
}