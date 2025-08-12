import java.util.Scanner;
public class TaskTwo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double average = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter score" + i + ": ");
            double score = input.nextDouble();
            average += score;
        }
        average /= 10;
        System.out.println("Average score: " + average);
    }
}
