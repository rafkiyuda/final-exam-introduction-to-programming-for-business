import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Class Quiz
 * 
 * PENJELASAN KONSEP:
 * Merepresentasikan riwayat nilai atau assessment matematika yang dikerjakan oleh siswa.
 * Menerapkan konsep 'Encapsulation' dengan variabel private dan hanya menyediakan metode getter (read-only).
 * Hal ini memastikan bahwa setelah nilai kuis dimasukkan melalui konstruktor, nilainya tidak dapat diubah lagi (immutable).
 * 
 * RELASI & ARSITEKTUR:
 * - Digunakan sebagai tipe objek pengisi daftar histori kuis yang dimiliki oleh kelas Student.
 */
public class Quiz {
    // Atribut privat terenkapsulasi
    private String title;
    private double score;
    
    /**
     * Konstruktor untuk merekam hasil kuis yang dikerjakan.
     * @param title Nama kuis / materi assessment.
     * @param score Skor numerik yang didapatkan (skala 0 - 100).
     */
    public Quiz(String title, double score) { 
        this.title = title; 
        this.score = score; 
    }
    
    // Getter untuk mengambil nama kuis
    public String getTitle() { 
        return title; 
    }
    
    // Getter untuk mengambil skor kuis
    public double getScore() { 
        return score; 
    }
}
