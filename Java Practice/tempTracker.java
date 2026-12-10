import java.util.Scanner;

public class tempTracker{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        double temps[] = new double[7];
        double sum = 0;

        for(int i = 0; i < temps.length; i++){

            System.out.print("Enter temperature for day " + i + ": ");
            double input = scanner.nextDouble();

            while (input < -10.0 || input > 50.0) {
                System.out.print("Invalid temperature! Re-enter: ");
                input = scanner.nextDouble();

            }
            temps[i] = input;
            sum += temps[i];

        }

        double avg = sum / temps.length;

        double highest = temps[0];
        int highIndex = 0;
        double lowest = temps[0];

        for(int i = 1; i < temps.length; i++){

            if(temps[i] > highest){
                highest = temps[i];
                highIndex = i;
            }
            if(temps[i] < lowest){
                lowest = temps[i];
            }

        }

        System.out.println("\nAverage temperature: " + avg);
        System.out.println("Highest temperature: " + highest + " (Day index: " + highIndex + ")");
        System.out.println("Lowest temperature: " + lowest);

        scanner.close();
    }
}
