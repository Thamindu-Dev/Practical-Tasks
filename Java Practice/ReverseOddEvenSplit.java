import java.util.Scanner;

public class ReverseOddEvenSplit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int original[] = new int[8];
        int evenArr[] = new int[8];
        int oddArr[] = new int[8];

        int evenCount = 0, oddCount = 0;


        for(int i = 0; i < original.length; i++){
            System.out.print("Enter input " + i + " : ");
            original[i] = input.nextInt();

        }

        System.out.print("Reverse order: ");
        for(int i = 7; i >= 0; i--){
            System.out.print(original[i] + " ");
        }

        for(int i = 0; i < original.length; i++){

            if(original[i] % 2 == 0){
                evenArr[evenCount++] = original[i];
            } else {
                oddArr[oddCount++] = original[i];
            }
        }

        System.out.print("\nEven numbers: ");
        for (int i = 0; i < evenCount; i++) System.out.print(evenArr[i] + " ");

        System.out.print("\nOdd numbers: ");
        for (int i = 0; i < oddCount; i++) System.out.print(oddArr[i] + " ");

        input.close();

    }
}
