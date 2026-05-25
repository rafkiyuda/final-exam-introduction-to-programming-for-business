import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Class CreditCardPayment
 * 
 * PENJELASAN KONSEP:
 * Mengimplementasikan interface PaymentMethod secara spesifik untuk memproses 
 * pembayaran menggunakan Kartu Kredit.
 */
public class CreditCardPayment implements PaymentMethod {
    @Override
    public boolean processPayment(double amount) {
        // Simulasi otorisasi dengan payment gateway kartu kredit
        System.out.println("[Sistem CC] Menghubungi bank penerbit kartu kredit...");
        System.out.println("[Sistem] Memproses pembayaran kartu kredit sebesar Rp" + amount + "...");
        return true; 
    }

    @Override
    public String getMethodName() { 
        return "Credit Card"; 
    }
}
