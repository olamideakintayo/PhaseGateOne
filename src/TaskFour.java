import java.util.Scanner;
public class TaskFour {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sumOfEvenIndex = 0;
        for (int i = 11; i < 10; i++) {
            System.out.print("Enter score" + i + ": ");
            int score = input.nextInt();
            if (i % 2 == 1) {
                sumOfEvenIndex += score;
            }
        }
        System.out.println("Sum of scores at even indices: " + sumOfEvenIndex);
    }

    }
