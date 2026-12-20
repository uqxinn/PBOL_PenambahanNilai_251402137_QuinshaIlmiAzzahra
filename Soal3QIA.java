// Kelas utama harus bernama sama dengan nama file (Soal3QIA)
public class Soal3QIA {
    // Method hitungBiaya dibuat static agar bisa dipanggil langsung dari main tanpa membuat objek
    static int hitungBiaya(int jam) {
        // Tarif jam pertama disimpan sebagai konstanta agar mudah diubah
        final int TARIF_JAM_PERTAMA = 3000;
        // Tarif tiap jam berikutnya disimpan sebagai konstanta
        final int TARIF_JAM_BERIKUTNYA = 2000;
        // Biaya maksimal per hari disimpan sebagai konstanta
        final int BIAYA_MAKSIMAL = 15000;

        // Validasi: durasi nol atau negatif tidak masuk akal, jadi biayanya 0
        if (jam <= 0) {
            // Mengembalikan 0 agar tidak terjadi perhitungan biaya yang salah
            return 0;
        }

        // Biaya = jam pertama + (sisa jam x tarif berikutnya); sisa jam adalah jam - 1
        int biaya = TARIF_JAM_PERTAMA + (jam - 1) * TARIF_JAM_BERIKUTNYA;

        // Jika biaya melewati batas harian, biaya dipotong menjadi batas maksimal
        if (biaya > BIAYA_MAKSIMAL) {
            // Biaya dibatasi agar pengendara tidak membayar lebih dari tarif maksimal
            biaya = BIAYA_MAKSIMAL;
        }

        // Biaya akhir dikembalikan ke pemanggil method
        return biaya;
    }

    // Method main adalah titik awal program dijalankan
    public static void main(String[] args) {
        // Lama parkir ketiga motor disimpan dalam array agar method bisa dipanggil berulang lewat loop
        int[] lamaParkir = {1, 4, 10};
        // Variabel total pendapatan dimulai dari 0 sebagai nilai awal penjumlahan
        int totalPendapatan = 0;

        // Perulangan for memproses satu motor pada setiap putaran
        for (int i = 0; i < lamaParkir.length; i++) {
            // Method yang sama dipanggil ulang dengan jam yang berbeda (tidak disalin tiga kali)
            int biaya = hitungBiaya(lamaParkir[i]);
            // Biaya motor ini ditampilkan; nomor motor = indeks + 1 karena indeks mulai dari 0
            System.out.println("Motor " + (i + 1) + " (" + lamaParkir[i] + " jam) : Rp" + biaya);
            // Biaya motor ini ditambahkan ke total pendapatan
            totalPendapatan += biaya;
        }

        // Total pendapatan dari ketiga motor ditampilkan setelah loop selesai
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
    }
}