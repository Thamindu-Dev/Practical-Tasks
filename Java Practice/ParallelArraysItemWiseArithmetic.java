import java.util.Scanner;

public class ParallelArraysItemWiseArithmetic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double unitPrice[] = {120.50, 450.00, 85.00, 310.75, 99.00, 250.00};
        int qty[] = {2, 1, 5, 3, 4, 2};
        double lineTotal[] = new double[6];
        double grandTotal = 0;

        for(int i = 0; i < 6; i++){
            lineTotal[i] = unitPrice[i] * qty[i];

            if(lineTotal[i] > 500.00){
                lineTotal[i] += (lineTotal[i] - (lineTotal[i] * 10/100));
            }
            grandTotal += lineTotal[i];
        }

        System.out.println("Item Index\tUnit Price\tQty\tFinal Line Total\tGrand Total");
        
        for(int i = 0; i < lineTotal.length; i++){
            System.out.println(i + "\t" + unitPrice[i] + "\t" + qty[i] + "\t" + lineTotal[i] + "\t" + grandTotal);
        }

        sc.close();
    }
}
