import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Interface PaymentMethod
 * 
 * PENJELASAN KONSEP:
 * Ini adalah sebuah 'Interface' (Antarmuka) yang bertindak sebagai kontrak standar.
 * Setiap kelas yang ingin menjadi metode pembayaran di MathChamp Learning System (MLS)
 * harus mengimplementasikan interface ini dan menyediakan logika konkrit untuk metode di dalamnya.
 * 
 * RELASI & ARSITEKTUR:
 * - Menjadi tipe data acuan umum (polimorfik) bagi sistem pembayaran.
 * - Diimplementasikan secara konkrit oleh kelas: CreditCardPayment, QrisPayment, dan VirtualAccountPayment.
 */
public interface PaymentMethod {
    /**
     * Memproses transaksi pembayaran sejumlah nominal tertentu.
     * @param amount Jumlah uang yang harus dibayar.
     * @return boolean True jika pembayaran berhasil, false jika sebaliknya.
     */
    boolean processPayment(double amount);

    /**
     * Mendapatkan nama metode pembayaran yang bersangkutan.
     * @return String Nama metode pembayaran (misal: "QRIS", "Credit Card").
     */
    String getMethodName();
}
