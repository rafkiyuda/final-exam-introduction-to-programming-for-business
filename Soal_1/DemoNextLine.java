import java.util.Scanner;

public class DemoNextLine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Input angka menggunakan nextLine()
        System.out.print("Masukkan angka: ");
        String data = input.nextLine();
        
        // Konversi String menjadi int
        int angka = Integer.parseInt(data);
        
        // Menampilkan hasil
        System.out.println("Nilai integer = " + angka);
        System.out.println("Hasil penambahan = " + (angka + 10));
        
        input.close();
    }
}
