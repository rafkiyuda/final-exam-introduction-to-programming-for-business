import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Class MLSApp
 * 
 * PENJELASAN KONSEP:
 * Merupakan kelas utama (Main Class) yang menginisialisasi sistem MathChamp Learning System.
 * Bertanggung jawab menyediakan runtime loop untuk simulasi login, logout, dan otentikasi peran.
 * 
 * BUKTI NYATA POLIMORFISME:
 * Di dalam kelas ini, variabel dengan tipe parent class `User loggedInUser` digunakan untuk
 * menampung objek turunan apa saja (`Parent` atau `Student`) secara fleksibel. Ketika memanggil
 * `loggedInUser.showMenu(scanner);`, sistem secara dinamis dan otomatis menentukan menu mana 
 * yang harus dirender bergantung pada instansi konkrit objek tersebut.
 */
public class MLSApp {
    // Database semu global untuk menyimpan akun-akun terdaftar di memori aplikasi
    public static List<User> users = new ArrayList<>();

    public static void main(String[] args) {
        // Data Awal: Pra-populasi satu akun orang tua untuk mempermudah demonstrasi aplikasi
        users.add(new Parent("parent", "123", "Budi Santoso"));
        
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;
        
        while(!exit) {
            System.out.println("\n=============================================");
            System.out.println("       MATHCHAMP LEARNING SYSTEM (MLS)");
            System.out.println("=============================================");
            System.out.println("Info Uji Coba: Login Orang Tua pakai 'parent' / '123'");
            System.out.println("1. Login");
            System.out.println("2. Exit");
            System.out.print("Pilih: ");
            String choice = scanner.nextLine();
            
            if (choice.equals("1")) {
                System.out.print("Username: ");
                String uname = scanner.nextLine();
                System.out.print("Password: ");
                String pwd = scanner.nextLine();
                
                // Polymorphic variable: dapat memegang objek Parent maupun Student
                User loggedInUser = null;
                for (User u : users) {
                    if (u.getUsername().equals(uname) && u.getPassword().equals(pwd)) {
                        loggedInUser = u;
                        break;
                    }
                }
                
                if (loggedInUser != null) {
                    // Polymorphism in action: showMenu() dipanggil secara dinamis
                    loggedInUser.showMenu(scanner);
                } else {
                    System.out.println("[Error] Username atau password salah. Coba lagi.");
                }
            } else if (choice.equals("2")) {
                exit = true;
                System.out.println("Terima kasih telah menggunakan MathChamp Learning System!");
            } else {
                System.out.println("Pilihan tidak terdaftar.");
            }
        }
        scanner.close();
    }
}
