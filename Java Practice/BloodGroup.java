import java.util.Scanner;

public class BloodGroup {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        char bloodTypes[] = new char[12];

        int groupA = 0;
        int groupB = 0;
        int groupO = 0;

        for(int i = 0; i < bloodTypes.length; i++){
            
            System.out.print("Enter doner " + (i + 1) + "'s blood group ('A', 'B', 'O'): ");
            char group = scanner.next().toUpperCase().charAt(0);

            while (group != 'A' && group != 'B' && group != 'O') {
                System.out.print("Invalid blood group. Enter 'A', 'B', or 'O': ");
                group = scanner.next().toUpperCase().charAt(0);
            }

            bloodTypes[i] = group;

            switch (group) {
                case 'A':
                    groupA++;
                    break;
                
                case 'B':
                    groupB++;
                    break;
                
                case 'O':
                    groupO++;
                    break;
            }
        }

        System.out.println("Blood group A: " + groupA);
        System.out.println("Blood group B: " + groupB);
        System.out.println("Blood group O: " + groupO);
        
        scanner.close();

    }
}
