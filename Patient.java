import java.sql.Timestamp;

class Patient {
    private int id;
    private String token;
    private String name;
    private String department;
    private String status;
    private Timestamp createdAt;
    private Timestamp servedAt;

    // Constructor
    public Patient(int id, String token, String name, String department, String status, Timestamp createdAt, Timestamp servedAt) {
        this.id = id;
        this.token = token;
        this.name = name;
        this.department = department;
        this.status = status;
        this.createdAt = createdAt;
        this.servedAt = servedAt;
    }

    // Getters for encapsulation
    public int getId() { return id; }
    public String getToken() { return token; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getStatus() { return status; }
    public Timestamp getCreatedAt() { return createdAt; }
    public Timestamp getServedAt() { return servedAt; }

    @Override
    public String toString() {
        return token + " | " + name + " (" + department + ")";
    }
}