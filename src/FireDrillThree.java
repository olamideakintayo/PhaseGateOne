import java.util.Scanner;

public class FireDrillThree {

    public static void main(String[] args) {
        int[] scores = TaskOne();
        TaskTwo();
        TaskThree();
        TaskFour(scores);
    }

    public static int[] TaskOne() {
        Scanner scanner = new Scanner(System.in);
        int[] scores = new int[10];

        for (int i = 0; i < scores.length; i++) {
            System.out.print("Enter score #" + (i + 1) + ": ");
            scores[i] = scanner.nextInt();
        }
        return scores;
    }
    public static void TaskTwo() {
        Scanner scanner = new Scanner(System.in);
        int[] scores = new int[10];

        for (int i = 0; i < scores.length; i++) {
            System.out.print("Enter score #" + (i + 1) + ": ");
            scores[i] = scanner.nextInt();
        }
        for (int score : scores) {
            System.out.println(score);
        }
    }

    public static void TaskThree() {
        Scanner scanner = new Scanner(System.in);
        int[] scores = new int[10];

        for (int i = 0; i < scores.length; i++) {
            System.out.print("Enter score #" + (i + 1) + ": ");
            scores[i] = scanner.nextInt();
        }
        for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i]);
            if (i < scores.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static int[] TaskFour(int[] scores) {
        for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i]);
            if (i < scores.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
        int[] evenIndexScores = new int[(scores.length + 1) / 2];
        int j = 0;
        for (int i = 0; i < scores.length; i += 2) {
            evenIndexScores[j++] = scores[i];
        }
        for (int i = 0; i < evenIndexScores.length; i++) {
            System.out.print(evenIndexScores[i]);
            if (i < evenIndexScores.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();

        return evenIndexScores;
    }

    public static int[] TaskFive(int[] scores) {
        for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i]);
            if (i < scores.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();

        int oddCount = scores.length / 2;
        int[] oddIndexScores = new int[oddCount];
        int j = 0;
        for (int i = 1; i < scores.length; i += 2) {
            oddIndexScores[j++] = scores[i];
        }
        for (int i = 0; i < oddIndexScores.length; i++) {
            System.out.print(oddIndexScores[i]);
            if (i < oddIndexScores.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();

        return oddIndexScores;
    }
}