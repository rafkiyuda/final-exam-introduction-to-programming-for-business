import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Class QrisPayment
 * 
 * PENJELASAN KONSEP:
 * Mengimplementasikan interface PaymentMethod secara spesifik untuk memproses 
 * pembayaran menggunakan pemindaian QRIS dinamis/statis.
 */
public class QrisPayment implements PaymentMethod {
    @Override
    public boolean processPayment(double amount) {
        // Simulasi generate QR Code dan menunggu konfirmasi pembayaran dari e-wallet
        System.out.println("[Sistem QRIS] Menghasilkan QR Code dinamis untuk nominal Rp" + amount + "...");
        System.out.println("[Sistem] Memverifikasi status scan QRIS sebesar Rp" + amount + "...");
        return true; 
    }

    @Override
    public String getMethodName() { 
        return "QRIS"; 
    }
}
