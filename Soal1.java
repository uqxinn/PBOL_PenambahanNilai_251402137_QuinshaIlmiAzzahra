// Scanner diimpor agar program bisa membaca input yang diketik pengguna
import java.util.Scanner;

// Kelas utama harus bernama sama dengan nama file (Soal1QIA)
public class Soal1QIA {
    // Method main adalah titik awal program dijalankan
    public static void main(String[] args) {
        // Harga kopi disimpan sebagai konstanta agar mudah diubah dan tidak "angka ajaib"
        final int HARGA_KOPI = 5000;
        // Harga teh juga disimpan sebagai konstanta karena nilainya tetap
        final int HARGA_TEH = 3000;
        // Batas minimal total belanja agar pembeli berhak mendapat diskon
        final int BATAS_DISKON = 50000;
        // Persentase diskon yang diberikan jika syarat terpenuhi
        final int PERSEN_DISKON = 10;

        // Objek Scanner dibuat untuk membaca input dari keyboard
        Scanner input = new Scanner(System.in);

        // Pengguna diminta mengisi jumlah kopi (tanpa pindah baris agar input sejajar)
        System.out.print("Jumlah kopi : ");
        // Jumlah kopi dibaca sebagai bilangan bulat karena gelas tidak bisa pecahan
        int jumlahKopi = input.nextInt();
        // Pengguna diminta mengisi jumlah teh
        System.out.print("Jumlah teh : ");
        // Jumlah teh dibaca sebagai bilangan bulat
        int jumlahTeh = input.nextInt();

        // Validasi: jumlah negatif tidak masuk akal, jadi program dihentikan dengan pesan
        if (jumlahKopi < 0 || jumlahTeh < 0) {
            // Pesan kesalahan ditampilkan agar pengguna tahu penyebab program berhenti
            System.out.println("Jumlah gelas tidak boleh negatif!");
            // Program diakhiri karena perhitungan tidak valid
            return;
        }

        // Total harga = (harga kopi x jumlah kopi) + (harga teh x jumlah teh)
        int totalHarga = (HARGA_KOPI * jumlahKopi) + (HARGA_TEH * jumlahTeh);

        // Diskon awalnya 0, dan hanya diubah jika syarat diskon terpenuhi
        int diskon = 0;
        // Cek apakah total harga mencapai batas minimal diskon (minimal, jadi pakai >=)
        if (totalHarga >= BATAS_DISKON) {
            // Diskon dihitung 10% dari total harga
            diskon = totalHarga * PERSEN_DISKON / 100;
        }

        // Total bayar adalah total harga setelah dikurangi diskon
        int totalBayar = totalHarga - diskon;

        // Total harga ditampilkan ke pembeli
        System.out.println("Total harga : Rp" + totalHarga);
        // Jumlah diskon ditampilkan (bernilai 0 jika tidak dapat diskon)
        System.out.println("Diskon : Rp" + diskon);
        // Jumlah yang harus dibayar ditampilkan sebagai hasil akhir
        System.out.println("Total bayar : Rp" + totalBayar);

        // Scanner ditutup untuk melepas sumber daya input
        input.close();
    }
}