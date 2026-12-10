import java.util.Scanner;

public class ParkingLotVehicleCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        char vehicles[] = new char[15];

        final int CAR = 200;
        final int BIKE = 50;
        final int VAN = 300;
        final int TWHEEL = 100;

        int countCar = 0, countBike = 0, countTwheel = 0, countVan = 0;

        System.out.println("Input tpes: Van 'V', Car 'C', Bike 'B', Three-wheeler 'T'\n");
        
        int sum = 0;
        
        for(int i = 0; i < vehicles.length; i++){
            System.out.print("Insert vehicle type: ");
            String input = scanner.nextLine().trim().toUpperCase();

            while (!input.equals("C") && !input.equals("B") && !input.equals("T") && !input.equals("V")){
                System.out.print("Incorrect input! Re-enter: ");
                input = scanner.nextLine().trim().toUpperCase();

            }

            vehicles[i] = input.charAt(0);

            switch (input) {
                case "C":
                    countCar++;
                    break;
                case "V":
                    countVan++;
                    break;
                case "B":
                    countBike++;
                    break;
                case "T":
                    countTwheel++;
                    break;
            
            }
        }

        int totalRevenue = (countCar * CAR) + (countBike * BIKE) + (countVan * VAN) + (countTwheel * TWHEEL);

        System.out.println("Total vehicles: " + totalRevenue);
        scanner.close();
    }
}
