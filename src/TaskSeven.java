import java.util.Scanner;
public class TaskSeven {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int evenSum = 0;
        int average = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter score" + i + ": ");
            int score = input.nextInt();
            if (score % 2 == 0) {
                evenSum += score;
            }
        }
        average = evenSum / 10;
        System.out.println("Sum of even scores: " + evenSum);
        System.out.println("Average score: " + average);
    }
}
