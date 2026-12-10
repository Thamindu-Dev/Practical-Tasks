import java.util.Scanner;

public class MCQGrader {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[][] responses = new char[4][6];
        char[] key = {'A', 'C', 'B', 'D', 'A', 'C'};
        int highestScore = -1, topCandidate = 0;

        for (int i = 0; i < 4; i++){
            System.out.println("--- Candidate " + (i + 1) + " ---");

            for (int j = 0; j < 6; j++) {
                System.out.print("Q" + (j + 1) + " answer: ");
                char ans = sc.next().toUpperCase().charAt(0);
                
                while (ans != 'A' && ans != 'B' && ans != 'C' && ans != 'D') {
                    System.out.print("Invalid option! Try again: ");
                    ans = sc.next().toUpperCase().charAt(0);
                }
                responses[i][j] = ans;
            }
        }

        for (int i = 0; i < 4; i++){
            int score = 0;
            
            for (int j = 0; j < 6; j++) {
                if (responses[i][j] == key[j]) score++;
            }

            double pct = (score / 6.0) * 100.0;
            String status = (score >= 4) ? "Passed" : "Failed";

            System.out.printf("Candidate %d: %d/6 (%.1f%%) - %s\n", (i + 1), score, pct, status);

            if (score > highestScore) {
                highestScore = score;
                topCandidate = i + 1;
            }

        }
        System.out.println("Highest scoring candidate: Candidate " + topCandidate);
        sc.close();
    }
}
