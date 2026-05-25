import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Class VirtualAccountPayment
 * 
 * PENJELASAN KONSEP:
 * Mengimplementasikan interface PaymentMethod secara spesifik untuk memproses 
 * pembayaran menggunakan kode transfer Virtual Account (VA) Bank.
 */
public class VirtualAccountPayment implements PaymentMethod {
    @Override
    public boolean processPayment(double amount) {
        // Simulasi pembuatan nomor VA unik dan verifikasi sistem perbankan
        System.out.println("[Sistem VA] Nomor VA aktif: 8801234567890");
        System.out.println("[Sistem] Menunggu pembayaran Virtual Account sebesar Rp" + amount + "...");
        return true; 
    }

    @Override
    public String getMethodName() { 
        return "Virtual Account"; 
    }
}
