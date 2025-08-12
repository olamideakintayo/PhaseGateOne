import java.util.Scanner;
public class TaskTen {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sum = 0;
        int tenValidScores = 0;
        double average = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter score" + i + ": ");
            int score = input.nextInt();
            sum += score;
            if (score >= 0 && score <= 100) {
                tenValidScores++;
            }
        }
        average = sum / tenValidScores;
        System.out.println("Average score: " + average);

    }
}
