package manager;

import model.Patient;
import java.util.*;

public class PatientManager {
    private DatabaseManager dbManager;

    public PatientManager(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }

    public DatabaseManager getDbManager() {
        return dbManager;
    }

    public boolean registerPatient(String token, String name, String department) {
        return dbManager.insertPatient(token, name, department);
    }

    public Patient serveNextPatient(String department) {
        Patient nextPatient = dbManager.getNextWaitingPatient(department);
        if (nextPatient != null) {
            dbManager.updatePatientToServed(nextPatient.getId());
        }
        return nextPatient;
    }

    public List<Patient> getWaitingPatients(String department) {
        return dbManager.getWaitingPatients(department);
    }
}