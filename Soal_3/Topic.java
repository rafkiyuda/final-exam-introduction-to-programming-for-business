import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Class Topic
 * 
 * PENJELASAN KONSEP:
 * Kelas ini merepresentasikan satu materi atau topik pembelajaran matematika di MLS.
 * Menerapkan prinsip 'Encapsulation' dengan membungkus atribut 'title' dan 'completed' 
 * menggunakan access modifier 'private'. Atribut tersebut tidak bisa diubah langsung secara bebas,
 * melainkan harus melalui metode getter dan setter yang terkendali secara publik.
 * 
 * RELASI & ARSITEKTUR:
 * - Disimpan di dalam list/koleksi di kelas Student (Agregasi: Student memiliki daftar Topic).
 */
public class Topic {
    // Atribut privat terenkapsulasi
    private String title;
    private boolean completed;
    
    /**
     * Konstruktor untuk menginisialisasi materi baru.
     * Status kelulusan/penyelesaian materi di-default sebagai false (belum selesai).
     * @param title Judul materi matematika.
     */
    public Topic(String title) { 
        this.title = title; 
        this.completed = false; 
    }
    
    // Getter untuk membaca judul topik
    public String getTitle() { 
        return title; 
    }
    
    // Getter untuk membaca status penyelesaian topik
    public boolean isCompleted() { 
        return completed; 
    }
    
    // Setter untuk memperbarui status penyelesaian topik
    public void setCompleted(boolean completed) { 
        this.completed = completed; 
    }
}
