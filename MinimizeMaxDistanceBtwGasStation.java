
import java.util.*;

public class Solution {

    public static double minimiseMaxDistance(int[] arr, int k) {

        int n = arr.length;

        int[] howMany = new int[n - 1];

        PriorityQueue<double[]> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b[0], a[0])
        );

        // Store initial distances between stations
        for (int i = 0; i < n - 1; i++) {

            double diff = arr[i + 1] - arr[i];

            pq.add(new double[]{diff, i});
        }

        // Place k new gas stations
        for (int gasStations = 1; gasStations <= k; gasStations++) {

            double[] tp = pq.poll();

            int secInd = (int) tp[1];

            howMany[secInd]++;

            double inidiff = arr[secInd + 1] - arr[secInd];

            double newSecLen = inidiff / (howMany[secInd] + 1.0);

            pq.add(new double[]{newSecLen, secInd});
        }

        return pq.peek()[0];
    }
}

