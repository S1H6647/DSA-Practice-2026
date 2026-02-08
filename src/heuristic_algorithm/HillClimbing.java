package heuristic_algorithm;

import java.util.Random;

public class HillClimbing {
    static String target = "Dog";

    static void main() {
        char[] best = generateRandomSolution(target.length());
        int bestScore = evaluate(best);
        int i = 1;
        while (true) {
            System.out.println(i + " Best score so far: " + bestScore + ", Solution: " + new String(best));
            if (bestScore == 0) {
                break;
            }
            char[] newSolution = best.clone();
            mutateSolution(newSolution);
            int score = evaluate(newSolution);
            if (score < bestScore) {
                best = newSolution;
                bestScore = score;
            }
            i++;
        }

//        char[] best = generateRandomSolution(13);
//        System.out.println(best);

    }

    public static char[] generateRandomSolution(int length) {
        char[] solution = new char[length];
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            solution[i] = (char) (random.nextInt(32, 126));
        }
        return solution;
    }

    public static int evaluate(char[] solution) {
        int diff = 0;
        for (int i = 0; i < target.length(); i++) {
            char s = solution[i];
            char t = target.charAt(i);
            diff += Math.abs((int) s - (int) t);
        }
        return diff;
    }

    public static void mutateSolution(char[] solution) {
        Random random = new Random();
        int index = random.nextInt(solution.length);
        solution[index] = (char) (random.nextInt(32, 126));
    }
}
