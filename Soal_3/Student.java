import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Class Student
 * 
 * PENJELASAN KONSEP:
 * Kelas ini mewakili peran Anak atau Siswa di MathChamp Learning System.
 * Menerapkan 'Inheritance' (Pewarisan) dengan melakukan `extends` dari kelas abstrak User.
 * 
 * RELASI & ARSITEKTUR:
 * - Menjadi sub-class dari User.
 * - Memiliki hubungan 'Aggregation/Composition' terhadap daftar `Topic` dan daftar `Quiz`.
 * - Dikontrol akses profilnya oleh kelas Parent (Orang Tua).
 */
public class Student extends User {
    // Atribut spesifik peran Student
    private int age;
    private List<Topic> topics;
    private List<Quiz> quizzes;

    /**
     * Konstruktor kelas Student.
     * Memanggil konstruktor User melalui kata kunci `super(...)` untuk mengeset kredensial login.
     * @param username Nama pengguna untuk masuk sistem.
     * @param password Kata sandi untuk masuk sistem.
     * @param name Nama lengkap anak.
     * @param age Usia anak saat ini.
     */
    public Student(String username, String password, String name, int age) {
        super(username, password, name);
        this.age = age;
        this.topics = new ArrayList<>();
        this.quizzes = new ArrayList<>();
        
        // Inisialisasi daftar materi default untuk siswa baru belajar
        topics.add(new Topic("Basic Addition & Subtraction"));
        topics.add(new Topic("Multiplication Table"));
        topics.add(new Topic("Fractions & Decimals"));
    }
    
    // Getter atribut spesifik student
    public int getAge() { return age; }
    public List<Topic> getTopics() { return topics; }
    public List<Quiz> getQuizzes() { return quizzes; }

    /**
     * Implementasi Konkrit (Overriding) dari metode showMenu() kelas abstrak User.
     * Menyediakan UI berbasis teks khusus untuk peran Student (Belajar Materi & Ujian Kuis).
     */
    @Override
    public void showMenu(Scanner scanner) {
        boolean exit = false;
        while(!exit) {
            System.out.println("\n=== STUDENT MENU ===");
            System.out.println("Welcome, " + getName() + "!");
            System.out.println("1. View Topics & Study");
            System.out.println("2. Take a Quiz");
            System.out.println("3. Logout");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();
            
            switch(choice) {
                case "1": studyTopic(scanner); break;
                case "2": takeQuiz(scanner); break;
                case "3": exit = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }
    
    // Fitur Student 1: Melihat daftar topik dan mengubah status belajarnya
    private void studyTopic(Scanner scanner) {
        System.out.println("\n--- Available Topics ---");
        for (int i = 0; i < topics.size(); i++) {
            System.out.println((i+1) + ". " + topics.get(i).getTitle() + " [" + (topics.get(i).isCompleted() ? "Completed" : "Incomplete") + "]");
        }
        System.out.print("Enter topic number to mark as completed (or 0 to cancel): ");
        try {
            int idx = Integer.parseInt(scanner.nextLine()) - 1;
            if (idx >= 0 && idx < topics.size()) {
                topics.get(idx).setCompleted(true);
                System.out.println("Congratulations! You have completed: " + topics.get(idx).getTitle());
            }
        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }
    
    // Fitur Student 2: Mengerjakan kuis dan menyimpan hasilnya
    private void takeQuiz(Scanner scanner) {
        System.out.print("\nEnter quiz name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your score (Simulated result 0-100): ");
        try {
            double score = Double.parseDouble(scanner.nextLine());
            quizzes.add(new Quiz(name, score));
            System.out.println("Quiz completed! Score has been saved.");
        } catch (Exception e) {
            System.out.println("Invalid input. Quiz cancelled.");
        }
    }
}
