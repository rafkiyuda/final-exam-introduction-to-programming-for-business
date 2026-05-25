import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Class Parent
 * 
 * PENJELASAN KONSEP:
 * Kelas ini mewakili peran Orang Tua di MathChamp Learning System.
 * Menerapkan 'Inheritance' (Pewarisan) dengan melakukan `extends` dari kelas abstrak User.
 * 
 * RELASI & ARSITEKTUR:
 * - Menjadi sub-class dari User.
 * - Memiliki hubungan 'Association/Composition' (Agregasi) dengan kelas Student (Parent menyimpan akun anaknya).
 * - Menghubungkan proses transaksi dengan objek bertipe interface `PaymentMethod` (Polimorfisme Pembayaran).
 */
public class Parent extends User {
    // Atribut spesifik peran Parent
    private boolean isSubscribed;
    private Student child; // Menyimpan referensi akun anak

    /**
     * Konstruktor kelas Parent.
     * Memanggil konstruktor User melalui kata kunci `super(...)` untuk mengeset kredensial login.
     * @param username Nama pengguna untuk masuk sistem.
     * @param password Kata sandi untuk masuk sistem.
     * @param name Nama lengkap orang tua.
     */
    public Parent(String username, String password, String name) {
        super(username, password, name);
        this.isSubscribed = false; // Status awal tidak aktif berlangganan
    }

    // Getter untuk mengecek status berlangganan orang tua
    public boolean isSubscribed() { return isSubscribed; }
    
    // Getter untuk mengambil data anak
    public Student getChild() { return child; }

    /**
     * Implementasi Konkrit (Overriding) dari metode showMenu() kelas abstrak User.
     * Menyediakan UI berbasis teks khusus untuk peran Parent (Beli langganan, Bikin akun anak, Pantau progres anak).
     */
    @Override
    public void showMenu(Scanner scanner) {
        boolean exit = false;
        while(!exit) {
            System.out.println("\n=== PARENT MENU ===");
            System.out.println("Welcome, " + getName() + "!");
            System.out.println("Subscription Active: " + (isSubscribed ? "Yes" : "No"));
            System.out.println("1. Buy / Renew Subscription");
            System.out.println("2. Setup Child Profile");
            System.out.println("3. View Child Progress & Assessment");
            System.out.println("4. Logout");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();
            
            switch(choice) {
                case "1": renewSubscription(scanner); break;
                case "2": setupChildProfile(scanner); break;
                case "3": viewChildProgress(); break;
                case "4": exit = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }
    
    // Fitur Parent 1: Melakukan pembelian/perpanjangan langganan tahunan
    private void renewSubscription(Scanner scanner) {
        System.out.println("\n--- Buy / Renew Subscription ---");
        System.out.println("Price: Rp 500,000 / year");
        System.out.println("Select Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. QRIS");
        System.out.println("3. Virtual Account");
        System.out.print("Choose (1-3): ");
        String choice = scanner.nextLine();
        
        // Polimorfisme: Mendeklarasikan referensi interface PaymentMethod
        PaymentMethod paymentMethod = null;
        if(choice.equals("1")) paymentMethod = new CreditCardPayment();
        else if (choice.equals("2")) paymentMethod = new QrisPayment();
        else if (choice.equals("3")) paymentMethod = new VirtualAccountPayment();
        
        if (paymentMethod != null) {
            // Polimorfisme: Memanggil metode processPayment secara dinamis berdasarkan wujud objek aktual
            boolean success = paymentMethod.processPayment(500000);
            if (success) {
                System.out.println("\nPayment using " + paymentMethod.getMethodName() + " successful!");
                this.isSubscribed = true;
                System.out.println("Subscription activated for 1 year.");
            }
        } else {
            System.out.println("Invalid payment method.");
        }
    }
    
    // Fitur Parent 2: Membuatkan akun anak agar bisa masuk sistem secara independen
    private void setupChildProfile(Scanner scanner) {
        if (!isSubscribed) {
            System.out.println("\nPlease buy a subscription first to setup a child profile.");
            return;
        }
        System.out.println("\n--- Setup Child Profile ---");
        System.out.print("Child Username: ");
        String uname = scanner.nextLine();
        System.out.print("Child Password: ");
        String pwd = scanner.nextLine();
        System.out.print("Child Name: ");
        String name = scanner.nextLine();
        System.out.print("Child Age: ");
        try {
            int age = Integer.parseInt(scanner.nextLine());
            this.child = new Student(uname, pwd, name, age);
            // Mendaftarkan objek anak ke dalam database global MLSApp
            MLSApp.users.add(this.child);
            System.out.println("Child profile created successfully! They can now login.");
        } catch (Exception e) {
            System.out.println("Invalid age format. Child profile creation failed.");
        }
    }
    
    // Fitur Parent 3: Memantau daftar topik yang dipelajari dan histori nilai kuis anak
    private void viewChildProgress() {
        if (child == null) {
            System.out.println("\nChild profile not set up yet.");
            return;
        }
        System.out.println("\n--- Child Learning Progress (" + child.getName() + ", Age " + child.getAge() + ") ---");
        
        // Membaca persentase topik yang telah diselesaikan anak
        List<Topic> topics = child.getTopics();
        int completed = 0;
        for (Topic t : topics) {
            if (t.isCompleted()) completed++;
        }
        double percentage = topics.size() > 0 ? ((double)completed / topics.size()) * 100 : 0;
        System.out.println("Topics Completed: " + completed + "/" + topics.size() + " (" + String.format("%.2f", percentage) + "%)");
        
        // Membaca histori kuis anak
        System.out.println("\n--- Assessment / Quiz Results ---");
        List<Quiz> quizzes = child.getQuizzes();
        if (quizzes.isEmpty()) {
            System.out.println("No quizzes taken yet.");
        } else {
            for (Quiz q : quizzes) {
                System.out.println("- " + q.getTitle() + " | Score: " + q.getScore());
            }
        }
    }
}
