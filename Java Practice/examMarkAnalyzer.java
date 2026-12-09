import java.util.Scanner;

public class examMarkAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] marks = new int[10];
        int sum = 0;
        int aboveAvg = 0;
        int belowForty = 0;

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter mark of Student " + (i + 1) + " : ");
            int mark = scanner.nextInt();

            while (mark < 0 || mark > 100) {
                System.out.print("Mark " + (i + 1) + " is invalid! Re-enter: ");
                mark = scanner.nextInt();
            }

            marks[i] = mark;
            sum += mark;
        }

        double avg = (double) sum / marks.length;

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] > avg) {
                aboveAvg++;
            }
            if (marks[i] < 40) {
                belowForty++;
            }
        }

        System.out.println("Class Average is: " + avg);
        System.out.println("No. of Students above average: " + aboveAvg);
        System.out.println("No. of Students below 40: " + belowForty);

        scanner.close();
    }
}