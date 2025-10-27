
import java.util.*;

class PatientManager {
    private DatabaseManager dbManager;

    public PatientManager(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }

    // Register a new patient
    public void registerPatient(Scanner sc) {
        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Invalid name!");
            return;
        }

        List<String> depts = dbManager.getDepartments();
        if (depts.isEmpty()) {
            System.out.println("No departments available!");
            return;
        }

        System.out.println("Select Department: ");
        for (int i = 0; i < depts.size(); i++) {
            System.out.println((i + 1) + ". " + depts.get(i));
        }
        int choice = sc.nextInt();
        sc.nextLine();
        if (choice < 1 || choice > depts.size()) {
            System.out.println("Invalid choice!");
            return;
        }

        String department = depts.get(choice - 1);
        String token = dbManager.generateToken(department);
        if (token == null) {
            System.out.println("Failed to generate token!");
            return;
        }

        if (dbManager.insertPatient(token, name, department)) {
            System.out.println("✅ Registered! Token: " + token);
        } else {
            System.out.println("❌ Registration failed!");
        }
    }

    // Serve next patient
    public void serveNext(Scanner sc) {
        List<String> depts = dbManager.getDepartments();
        if (depts.isEmpty()) {
            System.out.println("No departments available!");
            return;
        }

        System.out.println("Select Department to Serve: ");
        for (int i = 0; i < depts.size(); i++) {
            System.out.println((i + 1) + ". " + depts.get(i));
        }
        int choice = sc.nextInt();
        sc.nextLine();
        if (choice < 1 || choice > depts.size()) {
            System.out.println("Invalid choice!");
            return;
        }

        String department = depts.get(choice - 1);
        Patient next = dbManager.getNextWaitingPatient(department);
        if (next != null) {
            if (dbManager.updatePatientToServed(next.getId())) {
                System.out.println("👉 Now Serving: " + next);
            } else {
                System.out.println("❌ Serve failed!");
            }
        } else {
            System.out.println("⚠️ No patients waiting in " + department + ".");
        }
    }

    // Display all queues
    public void displayQueues() {
        System.out.println("\n--- Current Queues ---");
        List<String> depts = dbManager.getDepartments();
        for (String dept : depts) {
            System.out.print(dept + " Queue: ");
            List<Patient> queue = dbManager.getWaitingPatients(dept);
            if (queue.isEmpty()) {
                System.out.println("[]");
            } else {
                System.out.print("[");
                for (int i = 0; i < queue.size(); i++) {
                    System.out.print(queue.get(i));
                    if (i < queue.size() - 1) System.out.print(", ");
                }
                System.out.println("]");
            }
        }
    }
}