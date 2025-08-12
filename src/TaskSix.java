import java.util.Scanner;
public class TaskSix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int evenSum = 0;
        double average = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter score" + i + ": ");
            double score = input.nextDouble();
            if (score % 2 == 0) {
                evenSum += score;
            }
        }
        average = evenSum / 10;
        System.out.println("Sum of even scores: " + evenSum);
        System.out.println("Average score: " + average);
    }
}
