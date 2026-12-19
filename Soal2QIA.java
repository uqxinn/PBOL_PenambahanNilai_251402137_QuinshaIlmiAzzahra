// Kelas utama harus bernama sama dengan nama file (Soal2QIA)
public class Soal2QIA {
    // Method main adalah titik awal program dijalankan
    public static void main(String[] args) {
        // Kelima nilai kuis Andi disimpan dalam satu array agar mudah diproses dengan loop
        int[] nilai = {70, 85, 90, 60, 75};
        // Batas rata-rata minimal untuk dinyatakan lulus
        final double BATAS_LULUS = 70;

        // Variabel jumlah menampung total nilai, dimulai dari 0 sebagai nilai awal penjumlahan
        int jumlah = 0;
        // Nilai tertinggi diawali dari elemen pertama agar ada pembanding yang valid
        int tertinggi = nilai[0];
        // Nilai terendah juga diawali dari elemen pertama dengan alasan yang sama
        int terendah = nilai[0];

        // Perulangan for menelusuri setiap elemen array dari indeks 0 sampai terakhir
        for (int i = 0; i < nilai.length; i++) {
            // Nilai pada indeks ke-i ditambahkan ke jumlah total
            jumlah += nilai[i];
            // Jika nilai saat ini lebih besar dari rekor tertinggi, rekor diperbarui
            if (nilai[i] > tertinggi) {
                // Rekor tertinggi diganti dengan nilai saat ini
                tertinggi = nilai[i];
            }
            // Jika nilai saat ini lebih kecil dari rekor terendah, rekor diperbarui
            if (nilai[i] < terendah) {
                // Rekor terendah diganti dengan nilai saat ini
                terendah = nilai[i];
            }
        }

        // Jumlah di-cast ke double agar hasil bagi memiliki desimal (bukan dibulatkan)
        double rataRata = (double) jumlah / nilai.length;

        // Rata-rata ditampilkan (double otomatis tampil seperti 76.0)
        System.out.println("Rata-rata : " + rataRata);
        // Nilai tertinggi hasil pencarian di dalam loop ditampilkan
        System.out.println("Nilai tertinggi: " + tertinggi);
        // Nilai terendah hasil pencarian di dalam loop ditampilkan
        System.out.println("Nilai terendah : " + terendah);

        // Status ditentukan dari rata-rata: minimal 70 berarti lulus (jadi pakai >=)
        if (rataRata >= BATAS_LULUS) {
            // Jika rata-rata memenuhi batas, tampilkan status Lulus
            System.out.println("Status : Lulus");
        } else {
            // Jika rata-rata di bawah batas, tampilkan status Remedial
            System.out.println("Status : Remedial");
        }
    }
}