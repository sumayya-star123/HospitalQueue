 import java.util.*;
public class HospitalQueueSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DatabaseManager dbManager = new DatabaseManager();
        dbManager.connect();
        PatientManager patientManager = new PatientManager(dbManager);

        int option;
        do {
            System.out.println("\n=== Multi-Department Hospital Queue (OOP Version) ===");
            System.out.println("1. Register Patient");
            System.out.println("2. Serve Next Patient (Doctor Panel)");
            System.out.println("3. Display All Queues");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1 -> patientManager.registerPatient(sc);
                case 2 -> patientManager.serveNext(sc);
                case 3 -> patientManager.displayQueues();
                case 0 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice, try again!");
            }
        } while (option != 0);

        dbManager.disconnect();
        sc.close();
    }
}