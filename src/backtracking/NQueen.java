package backtracking;

import java.util.ArrayList;
import java.util.List;

public class NQueen {

    public static void main(String[] args) {
        int size = 4;
        char[][] board = new char[size][size];
        fill(board);

        List<List<String>> solutions = new ArrayList<>();
        placeQueen(board, 0, solutions);

        System.out.println("Total solutions: " + solutions.size());
        for (List<String> sol : solutions) {
            for (String row : sol) {
                System.out.println(row);
            }
            System.out.println("----");
        }
    }

    static void placeQueen(char[][] board, int col, List<List<String>> solutions) {
        if (col == board.length) {
            solutions.add(copyBoard(board));
            return;
        }

        for (int row = 0; row < board.length; row++) {
            if (isSafe(board, row, col)) {
                board[row][col] = 'Q';              // choose
                placeQueen(board, col + 1, solutions); // explore
                board[row][col] = 'X';              // un-choose
            }
        }
    }

    // only check left side because we fill columns left -> right
    static boolean isSafe(char[][] board, int row, int col) {
        // left in same row
        for (int j = 0; j < col; j++) {
            if (board[row][j] == 'Q') return false;
        }

        // Diagonally upward left
        int i = row;
        int j = col;
        while (i >= 0 && j >= 0) {
            if (board[i][j] == 'Q') {
                return false;
            }
            i--;
            j--;
        }
        // Diagonally upward right
        i = row;
        j = col;
        while (i >= 0 && j < board.length) {
            if (board[i][j] == 'Q') {
                return false;
            }
            i--;
            j++;
        }

        // Diagonally downward left
        i = row;
        j = col;
        while (i < board.length && j >= 0) {
            if (board[i][j] == 'Q') {
                return false;
            }
            i++;
            j--;
        }

        // Diagonally downward right
        i = row;
        j = col;
        while (i < board.length && j < board.length) {
            if (board[i][j] == 'Q') {
                return false;
            }
            i++;
            j++;
        }

        return true;
    }

    static void fill(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                board[i][j] = 'X';
            }
        }
    }

    static List<String> copyBoard(char[][] board) {
        List<String> snapshot = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            snapshot.add(new String(board[i]));
        }
        return snapshot;
    }
}
