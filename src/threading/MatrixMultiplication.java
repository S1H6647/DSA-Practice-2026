package threading;

import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MatrixMultiplication {

    static void main() {
        // Test with different matrix sizes
        int[] sizes = {100, 250, 500, 1000};

        System.out.println("=== Matrix Multiplication Performance Comparison ===\n");

        for (int size : sizes) {
            System.out.println("Matrix Size: " + size + "x" + size);

            // Generate random matrices
            int[][] matrixA = generateRandomMatrix(size, size);
            int[][] matrixB = generateRandomMatrix(size, size);

            // Single-threaded multiplication
            long startSingle = System.currentTimeMillis();
            int[][] resultSingle = multiplySingleThreaded(matrixA, matrixB);
            long endSingle = System.currentTimeMillis();
            long singleTime = endSingle - startSingle;

            // Multi-threaded multiplication (Row-based)
            long startMulti = System.currentTimeMillis();
            int[][] resultMulti = multiplyMultiThreaded(matrixA, matrixB);
            long endMulti = System.currentTimeMillis();
            long multiTime = endMulti - startMulti;

            // Verify correctness
            boolean correct = verifyResults(resultSingle, resultMulti);

            // Calculate speedup
            double speedup = (double) singleTime / multiTime;

            System.out.println("  Single-threaded: " + singleTime + " ms");
            System.out.println("  Multi-threaded:  " + multiTime + " ms");
            System.out.println("  Speedup:         " + String.format("%.2f", speedup) + "x");
            System.out.println("  Correctness:     " + (correct ? "PASS ✓" : "FAIL ✗"));
            System.out.println();
        }

        // Demonstrate CompletableFuture approach on smaller matrix
        System.out.println("=== CompletableFuture Approach Demo ===");
        int[][] smallA = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] smallB = {{9, 8, 7}, {6, 5, 4}, {3, 2, 1}};

        int[][] resultCF = multiplyUsingCompletableFuture(smallA, smallB);
        System.out.println("Input Matrix A:");
        printMatrix(smallA);
        System.out.println("Input Matrix B:");
        printMatrix(smallB);
        System.out.println("Result Matrix:");
        printMatrix(resultCF);
    }

    /**
     * Single-threaded matrix multiplication (baseline)
     * Time Complexity: O(n³)
     * Space Complexity: O(n²) for result matrix
     */
    public static int[][] multiplySingleThreaded(int[][] matrixA, int[][] matrixB) {
        int rowsA = matrixA.length;
        int colsA = matrixA[0].length;
        int colsB = matrixB[0].length;

        // Validate dimensions
        if (matrixB.length != colsA) {
            throw new IllegalArgumentException("Matrix dimensions incompatible for multiplication");
        }

        int[][] result = new int[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                int sum = 0;
                for (int k = 0; k < colsA; k++) {
                    sum += matrixA[i][k] * matrixB[k][j];
                }
                result[i][j] = sum;
            }
        }

        return result;
    }

    /**
     * Multi-threaded matrix multiplication using row-based parallelization
     * Each thread computes one or more rows of the result matrix
     */
    public static int[][] multiplyMultiThreaded(int[][] matrixA, int[][] matrixB) {
        int rowsA = matrixA.length;
        int colsA = matrixA[0].length;
        int colsB = matrixB[0].length;

        if (matrixB.length != colsA) {
            throw new IllegalArgumentException("Matrix dimensions incompatible for multiplication");
        }

        int[][] result = new int[rowsA][colsB];

        // Use available processor cores for optimal parallelism
        int coreCount = Runtime.getRuntime().availableProcessors();

        try (ExecutorService executor = Executors.newFixedThreadPool(coreCount)) {
            Future<?>[] futures = new Future[rowsA];

            // Submit tasks for each row
            for (int i = 0; i < rowsA; i++) {
                final int row = i;
                futures[i] = executor.submit(() -> {
                    for (int j = 0; j < colsB; j++) {
                        int sum = 0;
                        for (int k = 0; k < colsA; k++) {
                            sum += matrixA[row][k] * matrixB[k][j];
                        }
                        result[row][j] = sum;
                    }
                });
            }

            // Wait for all threads to complete
            for (Future<?> future : futures) {
                try {
                    future.get();
                } catch (Exception e) {
                    throw new RuntimeException("Error in matrix multiplication", e);
                }
            }
        }

        return result;
    }

    /**
     * Alternative implementation using CompletableFuture (matches existing codebase style)
     * Non-blocking approach with functional composition
     */
    public static int[][] multiplyUsingCompletableFuture(int[][] matrixA, int[][] matrixB) {
        int rowsA = matrixA.length;
        int colsA = matrixA[0].length;
        int colsB = matrixB[0].length;

        if (matrixB.length != colsA) {
            throw new IllegalArgumentException("Matrix dimensions incompatible for multiplication");
        }

        int[][] result = new int[rowsA][colsB];

        // Create CompletableFuture for each row computation
        CompletableFuture<?>[] futures = new CompletableFuture[rowsA];

        for (int i = 0; i < rowsA; i++) {
            final int row = i;
            futures[i] = CompletableFuture.supplyAsync(() -> {
                int[] rowResult = new int[colsB];
                for (int j = 0; j < colsB; j++) {
                    int sum = 0;
                    for (int k = 0; k < colsA; k++) {
                        sum += matrixA[row][k] * matrixB[k][j];
                    }
                    rowResult[j] = sum;
                }
                return rowResult;
            }).thenAcceptAsync(rowResult -> {
                // Copy computed row to result matrix
                System.arraycopy(rowResult, 0, result[row], 0, colsB);
            });
        }

        // Wait for all computations to complete
        CompletableFuture.allOf(futures).join();

        return result;
    }

    /**
     * Block-based parallelization for large matrices
     * Divides matrix into blocks for better cache efficiency
     */
    public static int[][] multiplyBlockParallel(int[][] matrixA, int[][] matrixB, int blockSize) {
        int rowsA = matrixA.length;
        int colsA = matrixA[0].length;
        int colsB = matrixB[0].length;

        if (matrixB.length != colsA) {
            throw new IllegalArgumentException("Matrix dimensions incompatible for multiplication");
        }

        int[][] result = new int[rowsA][colsB];
        int coreCount = Runtime.getRuntime().availableProcessors();

        try (ExecutorService executor = Executors.newFixedThreadPool(coreCount)) {
            // Calculate number of blocks
            int numRowBlocks = (rowsA + blockSize - 1) / blockSize;
            int numColBlocks = (colsB + blockSize - 1) / blockSize;

            Future<?>[] futures = new Future[numRowBlocks * numColBlocks];
            int futureIndex = 0;

            // Process blocks in parallel
            for (int blockRow = 0; blockRow < numRowBlocks; blockRow++) {
                for (int blockCol = 0; blockCol < numColBlocks; blockCol++) {
                    final int br = blockRow;
                    final int bc = blockCol;

                    futures[futureIndex++] = executor.submit(() -> {
                        int rowStart = br * blockSize;
                        int rowEnd = Math.min(rowStart + blockSize, rowsA);
                        int colStart = bc * blockSize;
                        int colEnd = Math.min(colStart + blockSize, colsB);

                        // Compute block
                        for (int i = rowStart; i < rowEnd; i++) {
                            for (int j = colStart; j < colEnd; j++) {
                                int sum = 0;
                                for (int k = 0; k < colsA; k++) {
                                    sum += matrixA[i][k] * matrixB[k][j];
                                }
                                result[i][j] = sum;
                            }
                        }
                    });
                }
            }

            // Wait for all blocks to complete
            for (Future<?> future : futures) {
                try {
                    future.get();
                } catch (Exception e) {
                    throw new RuntimeException("Error in block matrix multiplication", e);
                }
            }
        }

        return result;
    }

    /**
     * Utility method: Generate random matrix with given dimensions
     */
    private static int[][] generateRandomMatrix(int rows, int cols) {
        Random random = new Random();
        int[][] matrix = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = random.nextInt(10); // Values 0-9
            }
        }

        return matrix;
    }

    /**
     * Utility method: Verify two matrices are equal
     */
    private static boolean verifyResults(int[][] matrixA, int[][] matrixB) {
        if (matrixA.length != matrixB.length || matrixA[0].length != matrixB[0].length) {
            return false;
        }

        for (int i = 0; i < matrixA.length; i++) {
            for (int j = 0; j < matrixA[0].length; j++) {
                if (matrixA[i][j] != matrixB[i][j]) {
                    return false;
                }
            }
        }

        return true;
    }

    /**
     * Utility method: Print matrix (for small matrices)
     */
    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.print("  ");
            for (int val : row) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }
    }
}
