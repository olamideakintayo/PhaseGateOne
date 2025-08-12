import java.util.Scanner;
public class TaskThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double sum = 0;
        double average = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter score " + i + ": ");
            double score = input.nextDouble();
            sum += score;
        }
        average = sum / 10;
        System.out.println("Sum of scores: " + sum);
        System.out.println("Average score: " + average);
    }
}
