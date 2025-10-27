# Hospital Queue Management System

This project is a Java Swing application designed to manage patient queues in a hospital setting. It allows users to register new patients, serve the next patient, and display current queues for all departments.

## Project Structure

```
HospitalQueueSwingApp
├── src
│   ├── Main.java
│   ├── gui
│   │   ├── MainFrame.java
│   │   ├── RegisterPatientPanel.java
│   │   ├── ServePatientPanel.java
│   │   └── QueueDisplayPanel.java
│   ├── model
│   │   ├── Patient.java
│   │   └── Department.java
│   ├── manager
│   │   ├── DatabaseManager.java
│   │   └── PatientManager.java
│   └── util
│       └── DBUtil.java
├── README.md
```

## Features

- **Register Patient**: Users can enter patient details and register them in the system.
- **Serve Next Patient**: Users can select a department and serve the next patient in line.
- **Display Queues**: Users can view the current queues for all departments, showing waiting patients.

## Setup Instructions

1. **Clone the Repository**: 
   ```
   git clone <repository-url>
   ```

2. **Navigate to the Project Directory**:
   ```
   cd HospitalQueueSwingApp
   ```

3. **Compile the Project**:
   ```
   javac -d bin src/**/*.java
   ```

4. **Run the Application**:
   ```
   java -cp bin Main
   ```

## Usage

- Upon running the application, the main window will appear with options to register patients, serve patients, and display queues.
- Follow the prompts in the GUI to interact with the system.

## Dependencies

- Java Development Kit (JDK) 8 or higher
- MySQL Database (for patient data storage)

## License

This project is licensed under the MIT License. See the LICENSE file for more details.