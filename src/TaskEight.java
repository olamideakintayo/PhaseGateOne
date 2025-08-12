import java.util.Scanner;
public class TaskEight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int TenValidScores = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter score" + i + ": ");
            int score = input.nextInt();
            if (score >= 0 && score <= 100) {
                TenValidScores++;
            }
        }
        System.out.println("Number of valid scores: " + TenValidScores);
    }
}
