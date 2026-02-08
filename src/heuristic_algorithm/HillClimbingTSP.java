package heuristic_algorithm;

import java.util.Arrays;
import java.util.Random;

public class HillClimbingTSP {

    // Cost matrix A (from your image). A[i][j] = cost from city i to city j
    static final int[][] A = {
            {0, 10, 15, 20},
            {5, 0, 9, 10},
            {6, 13, 0, 12},
            {8, 8, 9, 0}
    };

    static final int N = A.length;
    static final Random rand = new Random();

    public static void main(String[] args) {

        // 1) Start with a random tour
        int[] bestTour = randomTour(N);
        int bestCost = tourCost(bestTour);

        System.out.println("Initial tour: " + Arrays.toString(bestTour) + " cost=" + bestCost);

        // 2) Hill climbing: repeatedly move to a better neighbor
        boolean improved = true;
        while (improved) {
            improved = false;

            // Find the best neighbor by trying all swaps (steepest-ascent / best-improvement)
            int[] candidateBestTour = bestTour;
            int candidateBestCost = bestCost;

            for (int i = 1; i < N; i++) {          // start from 1 to keep city 0 fixed as start
                for (int j = i + 1; j < N; j++) {

                    int[] neighbor = bestTour.clone();
                    swap(neighbor, i, j);

                    int neighborCost = tourCost(neighbor);

                    if (neighborCost < candidateBestCost) {
                        candidateBestCost = neighborCost;
                        candidateBestTour = neighbor;
                        improved = true;
                    }
                }
            }

            // If we found a better neighbor, move there
            if (improved) {
                bestTour = candidateBestTour;
                bestCost = candidateBestCost;
                System.out.println("Improved to:  " + Arrays.toString(bestTour) + " cost=" + bestCost);
            }
        }

        System.out.println("\nFinal (local optimum) tour: " + Arrays.toString(bestTour) + " cost=" + bestCost);
        System.out.println("Route form: " + routeString(bestTour));
    }

    // ---------- Hill Climbing helpers ----------

    // Generate a random tour (a random permutation of 0..n-1)
    // Keeps city 0 at index 0 for consistency (same start city).
    static int[] randomTour(int n) {
        int[] tour = new int[n];
        for (int i = 0; i < n; i++) tour[i] = i;

        // shuffle positions 1..n-1
        for (int i = 1; i < n; i++) {
            int j = 1 + rand.nextInt(n - 1); // random in [1..n-1]
            swap(tour, i, j);
        }
        return tour;
    }

    // Compute full TSP tour cost: sum of consecutive edges + return to start
    static int tourCost(int[] tour) {
        int cost = 0;

        // consecutive edges
        for (int i = 0; i < tour.length - 1; i++) {
            cost += A[tour[i]][tour[i + 1]];
        }

        // return to start
        cost += A[tour[tour.length - 1]][tour[0]];

        return cost;
    }

    // Swap two positions in a tour (neighbor move)
    static void swap(int[] tour, int i, int j) {
        int temp = tour[i];
        tour[i] = tour[j];
        tour[j] = temp;
    }

    // Pretty route output: 0->1->...->0 (converted to 1-based city labels)
    static String routeString(int[] tour) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tour.length; i++) {
            sb.append(tour[i] + 1);
            sb.append(" -> ");
        }
        sb.append(tour[0] + 1);
        return sb.toString();
    }
}
