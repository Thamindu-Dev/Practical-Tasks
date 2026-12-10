import java.util.Arrays;
import java.util.Scanner;

public class ElecBillCal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double LOW = 2500.00;
        double MID = 7500.00;

        int lowStatus = 0;
        int midStatus = 0;
        int highStatus = 0;

        double bills[] = new double[10];

        for (int i = 0; i < bills.length; i++){
            System.out.print("Enter house " + (i + 1) + " monthly bill amount: ");
            double amount = input.nextDouble();

            bills[i] = amount;
        }


        System.out.println(Arrays.toString(bills));

        for(int i = 0; i < bills.length; i++){

            if(bills[i] < LOW){
                lowStatus++;

            } else if (bills[i] <= MID){
                midStatus++;

            } else {
                highStatus++;
            }
        }

        System.out.println("Low\tMid\tHigh");
        System.out.print(lowStatus + "\t" + midStatus + "\t" + highStatus);
    }
}
