import java.util.Scanner;

public class LinearSearchAndDuplicateCounter {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] inventory = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Enter product code " + (i + 1) + ": ");
            inventory[i] = sc.nextInt();
        }

        System.out.print("Enter searchCode: ");
        int searchCode = sc.nextInt();
        int count = 0;

        for (int i = 0; i < 10; i++) {
            if (inventory[i] == searchCode) {
                if (count == 0) System.out.print("Product found at index: ");
                System.out.print(i + " ");
                count++;
            }
        }

        if (count > 0) {
            System.out.println("\nTotal occurrences: " + count);
        } else {
            System.out.println("Product not available");
        }
        sc.close();
    }
}