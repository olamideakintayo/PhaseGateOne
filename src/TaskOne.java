import java.util.Scanner;

public class TaskOne {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double sum = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter score" + i + ": ");
            double score = input.nextDouble();
            sum += score;
        }
        System.out.println("Sum of scores: " + sum);
    }
}
