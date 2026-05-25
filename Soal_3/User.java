import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Abstract Class User
 * 
 * PENJELASAN KONSEP:
 * Kelas abstrak ini berfungsi sebagai cetak biru (blueprint) tertinggi bagi seluruh pengguna di MLS.
 * Kelas ini tidak dapat diinstansiasi menjadi objek secara langsung (tidak bisa: new User()).
 * Menerapkan 'Inheritance' (Pewarisan) di mana semua atribut umum (username, password, name) 
 * dideklarasikan di sini agar diwariskan secara otomatis ke semua sub-class.
 * 
 * METODE ABSTRAK (Polimorfisme):
 * - Metode `showMenu` dideklarasikan sebagai metode abstrak tanpa isi. 
 *   Setiap sub-class wajib menuliskan logika menunya masing-masing secara spesifik (Overriding).
 */
abstract public class User {
    // Atribut privat bersama yang diwariskan ke subclass
    private String username;
    private String password;
    private String name;

    /**
     * Konstruktor kelas induk untuk inisialisasi kredensial pengguna baru.
     * @param username Akun login unik.
     * @param password Kata sandi akun.
     * @param name Nama lengkap pengguna.
     */
    public User(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
    }
    
    // Getter kredensial umum
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getName() { return name; }
    
    // Setter kata sandi jika dibutuhkan perubahan data
    public void setPassword(String pwd) { this.password = pwd; }
    
    /**
     * Metode abstrak showMenu.
     * Merupakan fondasi Polimorfisme di mana pemanggilan menu dilakukan secara seragam lewat tipe User, 
     * tetapi tampilan dan fiturnya disesuaikan dengan objek aslinya saat runtime.
     * @param scanner Objek input scanner dari kelas utama.
     */
    public abstract void showMenu(Scanner scanner);
}
