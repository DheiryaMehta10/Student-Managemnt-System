import java.io.*;
import java.util.*;

public class StudentManagement {
    static List<Student> studentList = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Initialize with default student
        studentList.add(new Student("Dheirya"));
        
        // Load from file if exists
        loadFromFile();
        
        // Main loop
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getChoice();
            switch (choice) {
                case 1:
                    showStudentList();
                    break;
                case 2:
                    addNewStudent();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    editStudent();
                    break;
                case 6:
                    sortStudentList();
                    break;
                case 7:
                    displayStudentCount();
                    break;
                case 8:
                    clearStudentList();
                    break;
                case 9:
                    saveToFile();
                    break;
                case 10:
                    running = false;
                    System.out.println("Exiting the program. Goodbye!");
                    break;
                default:
                    System.out.println("Please enter a valid choice (1-10).");
            }
            if (running) {
                System.out.print("\nPress Enter to continue...");
                scanner.nextLine();
                // Simple screen clear attempt (may not work in all consoles)
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        }
        scanner.close();
    }

    static void displayMenu() {
        System.out.println("\n=== Student Management System ===");
        System.out.println("[1] Show the List of Students");
        System.out.println("[2] Add New Student");
        System.out.println("[3] Search Student");
        System.out.println("[4] Delete a Student");
        System.out.println("[5] Edit a Student");
        System.out.println("[6] Sort Student List");
        System.out.println("[7] Display Student Count");
        System.out.println("[8] Clear Student List");
        System.out.println("[9] Save to File");
        System.out.println("[10] Exit");
        System.out.println("==================================");
    }

    static int getChoice() {
        while (true) {
            try {
                System.out.print("Enter your choice: ");
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice >= 1 && choice <= 10) {
                    return choice;
                } else {
                    System.out.println("Invalid choice. Please enter a number between 1 and 10.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    static void showStudentList() {
        if (studentList.isEmpty()) {
            System.out.println("No students in the list.");
        } else {
            System.out.println("Student List:");
            for (int i = 0; i < studentList.size(); i++) {
                System.out.println((i + 1) + ". " + studentList.get(i).getName());
            }
        }
    }

    static void addNewStudent() {
        System.out.print("Enter New Student Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Student name cannot be empty.");
            return;
        }
        // Check for duplicates (case-insensitive)
        boolean exists = studentList.stream().anyMatch(s -> s.getName().equalsIgnoreCase(name));
        if (exists) {
            System.out.println("This student '" + name + "' already exists in the list.");
        } else {
            studentList.add(new Student(name));
            System.out.println("Student '" + name + "' added successfully.");
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student Name to Search: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Search name cannot be empty.");
            return;
        }
        boolean found = false;
        for (Student student : studentList) {
            if (student.getName().equalsIgnoreCase(name)) {
                System.out.println("Record found: " + student.getName());
                found = true;
                break; // Assuming unique names
            }
        }
        if (!found) {
            System.out.println("No record found for '" + name + "'.");
        }
    }

    static void deleteStudent() {
        System.out.print("Enter Student Name to Delete: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Delete name cannot be empty.");
            return;
        }
        boolean removed = studentList.removeIf(s -> s.getName().equalsIgnoreCase(name));
        if (removed) {
            System.out.println("Student '" + name + "' deleted successfully.");
        } else {
            System.out.println("No record found for '" + name + "'.");
        }
    }

    static void editStudent() {
        System.out.print("Enter Current Student Name to Edit: ");
        String oldName = scanner.nextLine().trim();
        if (oldName.isEmpty()) {
            System.out.println("Current name cannot be empty.");
            return;
        }
        for (Student student : studentList) {
            if (student.getName().equalsIgnoreCase(oldName)) {
                System.out.print("Enter New Name: ");
                String newName = scanner.nextLine().trim();
                if (newName.isEmpty()) {
                    System.out.println("New name cannot be empty.");
                    return;
                }
                // Check if new name already exists
                boolean exists = studentList.stream().anyMatch(s -> s.getName().equalsIgnoreCase(newName) && !s.getName().equalsIgnoreCase(oldName));
                if (exists) {
                    System.out.println("A student with the name '" + newName + "' already exists.");
                } else {
                    student.setName(newName);
                    System.out.println("Student name updated to '" + newName + "'.");
                }
                return;
            }
        }
        System.out.println("No record found for '" + oldName + "'.");
    }

    static void sortStudentList() {
        studentList.sort(Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER));
        System.out.println("Student list sorted alphabetically.");
        showStudentList();
    }

    static void displayStudentCount() {
        System.out.println("Total number of students: " + studentList.size());
    }

    static void clearStudentList() {
        System.out.print("Are you sure you want to clear the entire list? (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        if (confirm.equals("yes")) {
            studentList.clear();
            System.out.println("Student list cleared.");
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    static void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("students.txt"))) {
            for (Student student : studentList) {
                writer.println(student.getName());
            }
            System.out.println("Student list saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }

    static void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    studentList.add(new Student(line.trim()));
                }
            }
            System.out.println("Student list loaded from file.");
        } catch (FileNotFoundException e) {
            // File doesn't exist, start with empty or default list
        } catch (IOException e) {
            System.out.println("Error loading from file: " + e.getMessage());
        }
    }

    static class Student {
        private String name;

        public Student(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}