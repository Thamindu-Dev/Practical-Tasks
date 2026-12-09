import java.util.Scanner;

public class positiveEvenCollector {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int validNums[] = new int[8];

        // initialize all to -1
        for(int i = 0; i < validNums.length; i++){
            validNums[i] = -1;
        }

        int count = 0;
        int sum = 0;

        while(count < validNums.length) {
            
            System.out.print("Enter a positive even number (" + (count + 1) + "/8): ");
            int num = input.nextInt();

            if(num > 0 && num % 2 == 0){
                validNums[count] = num;
                sum += num;
                count++;
            } else {
                System.out.println("Invalid number! Must be positive AND even.");
            }
        }

        System.out.println("\nIndex\tValue");

        for(int i = 0; i < validNums.length; i++){
            System.out.println(i + "\t" + validNums[i]);
        }

        System.out.println("\nTotal Sum: " + sum);

        input.close();

    }
}
