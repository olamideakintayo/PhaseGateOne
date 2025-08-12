import java.util.Scanner;
public class TaskNine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int tenValidScores = 0;
        double sum = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter score" + i + ": ");
            int score = input.nextInt();
            sum += score;
            tenValidScores++;
        }
        System.out.println("Sum of scores: " + sum);
        System.out.println("Number of valid scores: " + tenValidScores);
    }
}
