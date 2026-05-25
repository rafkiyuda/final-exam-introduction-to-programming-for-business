import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Class Student representing the student data and grade calculation.
 * LO 2: Java programming to solve real world business problems.
 */
class Student {
    private String id;
    private String name;
    private double assignment;
    private double midExam;
    private double finalExam;

    public Student(String id, String name, double assignment, double midExam, double finalExam) {
        this.id = id;
        this.name = name;
        this.assignment = assignment;
        this.midExam = midExam;
        this.finalExam = finalExam;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getAssignment() {
        return assignment;
    }

    public double getMidExam() {
        return midExam;
    }

    public double getFinalExam() {
        return finalExam;
    }

    /**
     * Calculates the Final Score (Nilai Akhir) based on weighted components:
     * - Assignment: 20%
     * - Mid Exam: 30%
     * - Final Exam: 50%
     */
    public double getFinalScore() {
        return (assignment * 0.20) + (midExam * 0.30) + (finalExam * 0.50);
    }

    /**
     * Map Final Score to Grade letter using selection structure.
     */
    public String getGrade() {
        double score = getFinalScore();
        
        // Table 2. Mapping Grade
        if (score >= 90.0 && score <= 100.0) {
            return "A";
        } else if (score >= 85.0 && score < 90.0) {
            return "A-";
        } else if (score >= 80.0 && score < 85.0) {
            return "B+";
        } else if (score >= 75.0 && score < 80.0) {
            return "B";
        } else if (score >= 70.0 && score < 75.0) {
            return "B-";
        } else if (score >= 65.0 && score < 70.0) {
            return "C";
        } else if (score >= 51.0 && score < 65.0) {
            return "D";
        } else {
            return "E";
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();
        int targetCount = 30;

        System.out.println("=========================================");
        System.out.println("     STUDENT GRADING SYSTEM (LO 2)       ");
        System.out.println("=========================================");
        System.out.println("Choose an option to start:");
        System.out.println("1. Input 30 Students Manually");
        System.out.println("2. Input Custom Number of Students Manually");
        System.out.println("3. Run Demo with 30 Prepopulated Students");
        System.out.println("4. Exit");
        System.out.print("Select choice (1-4): ");

        int choice = 1;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input format. Defaulting to Option 1.");
        }

        if (choice == 4) {
            System.out.println("Exiting program. Goodbye!");
            scanner.close();
            return;
        } else if (choice == 2) {
            System.out.print("Enter the number of students to input: ");
            try {
                targetCount = Integer.parseInt(scanner.nextLine().trim());
                if (targetCount <= 0) {
                    System.out.println("Invalid number. Defaulting to 30.");
                    targetCount = 30;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Defaulting to 30.");
                targetCount = 30;
            }
        } else if (choice == 3) {
            System.out.println("\nGenerating 30 prepopulated students...");
            generateSampleStudents(students);
            printResults(students);
            scanner.close();
            return;
        } else if (choice != 1) {
            System.out.println("Invalid option. Defaulting to Option 1.");
        }

        // Repetition: Read inputs for the students
        for (int i = 1; i <= targetCount; i++) {
            System.out.println("\n-----------------------------------------");
            System.out.println("Input data for Student #" + i + " of " + targetCount);
            System.out.println("-----------------------------------------");
            
            System.out.print("Enter ID: ");
            String id = scanner.nextLine().trim();
            while (id.isEmpty()) {
                System.out.print("ID cannot be empty. Enter ID: ");
                id = scanner.nextLine().trim();
            }

            System.out.print("Enter Name: ");
            String name = scanner.nextLine().trim();
            while (name.isEmpty()) {
                System.out.print("Name cannot be empty. Enter Name: ");
                name = scanner.nextLine().trim();
            }

            double assignment = readValidScore(scanner, "Assignment");
            double midExam = readValidScore(scanner, "Mid Exam");
            double finalExam = readValidScore(scanner, "Final Exam");

            students.add(new Student(id, name, assignment, midExam, finalExam));
        }

        printResults(students);
        scanner.close();
    }

    /**
     * Reads a valid double score between 0 and 100.
     * Uses selection and repetition for validation.
     */
    private static double readValidScore(Scanner scanner, String scoreType) {
        double score = -1;
        while (score < 0 || score > 100) {
            System.out.print("Enter " + scoreType + " Score (0-100): ");
            try {
                score = Double.parseDouble(scanner.nextLine().trim());
                if (score < 0 || score > 100) {
                    System.out.println("Error: Score must be between 0 and 100.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid numeric value.");
            }
        }
        return score;
    }

    /**
     * Outputs final data of all students using repetition.
     */
    private static void printResults(List<Student> students) {
        System.out.println("\n=========================================================================================");
        System.out.println("                                 STUDENT GRADING RESULTS                                 ");
        System.out.println("=========================================================================================");
        System.out.printf("| %-15s | %-25s | %-15s | %-10s |\n", "ID", "Name", "Nilai Akhir", "Grade");
        System.out.println("-----------------------------------------------------------------------------------------");
        for (Student s : students) {
            System.out.printf("| %-15s | %-25s | %-15.2f | %-10s |\n",
                    s.getId(),
                    s.getName(),
                    s.getFinalScore(),
                    s.getGrade());
        }
        System.out.println("=========================================================================================");
        System.out.println("Total Students: " + students.size());
    }

    /**
     * Generates a predefined set of 30 students to facilitate quick demonstration and grading.
     */
    private static void generateSampleStudents(List<Student> students) {
        String[] firstNames = {"Alice", "Bob", "Charlie", "David", "Emma", "Frank", "Grace", "Henry", "Ivy", "Jack", 
                               "Kate", "Liam", "Mia", "Noah", "Olivia", "Peter", "Quinn", "Ryan", "Sophia", "Thomas",
                               "Ursula", "Victor", "Wendy", "Xavier", "Yvonne", "Zach", "Alex", "Bella", "Chris", "Diana"};
        String[] lastNames = {"Smith", "Johnson", "Williams", "Brown", "Jones", "Miller", "Davis", "Garcia", "Rodriguez", "Wilson",
                              "Martinez", "Anderson", "Taylor", "Thomas", "Hernandez", "Moore", "Martin", "Jackson", "Thompson", "White",
                              "Lopez", "Lee", "Gonzalez", "Harris", "Clark", "Lewis", "Robinson", "Walker", "Perez", "Hall"};

        // Exact grades to cover all grade bands in Table 2:
        // A, A-, B+, B, B-, C, D, E
        for (int i = 1; i <= 30; i++) {
            String id = "MHS" + String.format("%03d", i);
            String name = firstNames[i - 1] + " " + lastNames[i - 1];
            
            double assignment, midExam, finalExam;
            
            // Distribute grades across different tiers
            switch (i % 8) {
                case 1: // A (90 - 100)
                    assignment = 95.0; midExam = 95.0; finalExam = 95.0; // final score: 95.0
                    break;
                case 2: // A- (85 - 89)
                    assignment = 88.0; midExam = 88.0; finalExam = 88.0; // final score: 88.0
                    break;
                case 3: // B+ (80 - 84)
                    assignment = 82.0; midExam = 82.0; finalExam = 82.0; // final score: 82.0
                    break;
                case 4: // B (75 - 79)
                    assignment = 77.0; midExam = 77.0; finalExam = 77.0; // final score: 77.0
                    break;
                case 5: // B- (70 - 74)
                    assignment = 72.0; midExam = 72.0; finalExam = 72.0; // final score: 72.0
                    break;
                case 6: // C (65 - 69)
                    assignment = 67.0; midExam = 67.0; finalExam = 67.0; // final score: 67.0
                    break;
                case 7: // D (51 - 64)
                    assignment = 58.0; midExam = 58.0; finalExam = 58.0; // final score: 58.0
                    break;
                default: // E (< 50)
                    assignment = 40.0; midExam = 40.0; finalExam = 40.0; // final score: 40.0
                    break;
            }
            students.add(new Student(id, name, assignment, midExam, finalExam));
        }
    }
}
