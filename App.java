import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM ANALISIS NILAI MAHASISWA ===");
        System.out.print("\nMasukkan jumlah mahasiswa: ");
        int jumlah = input.nextInt();

        // 1. Deklarasi Array
        int[] nilaiMahasiswa = new int[jumlah];

        // 2. Perulangan untuk Input Nilai
        for (int i = 0; i < jumlah; i++) {
            System.out.print("\nMasukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            int tempNilai = input.nextInt();

            // 3. Perbandingan (Validation)
            if (tempNilai < 0 || tempNilai > 100) {
                System.out.println("Nilai tidak valid! Masukkan antara 0-100.");
                i--; // ulang input
            } else {
                nilaiMahasiswa[i] = tempNilai;
            }
        }

        // --- KERJAKAN LOGIKA DI BAWAH INI ---

        // 4. Hitung Rata-rata, Tertinggi, Terendah
        int total = 0;
        int tertinggi = nilaiMahasiswa[0];
        int terendah = nilaiMahasiswa[0];

        for (int i = 0; i < jumlah; i++) {
            total += nilaiMahasiswa[i];

            if (nilaiMahasiswa[i] > tertinggi) {
                tertinggi = nilaiMahasiswa[i];
            }

            if (nilaiMahasiswa[i] < terendah) {
                terendah = nilaiMahasiswa[i];
            }
        }

        double rataRata = (double) total / jumlah;

        // 5. Tampilkan Hasil dan Status Kelulusan
        int jumlahLulus = 0;
        int diAtasRata = 0;

        System.out.println("\n--- HASIL KELULUSAN ---");

        for (int i = 0; i < jumlah; i++) {

            String status;

            if (nilaiMahasiswa[i] > 75) {
                status = "Lulus";
                jumlahLulus++;
            } else {
                status = "Tidak Lulus";
            }

            if (nilaiMahasiswa[i] > rataRata) {
                diAtasRata++;
            }

            System.out.println("Mahasiswa " + (i + 1) + ": "
                    + nilaiMahasiswa[i] + " (" + status + ")");
        }

        System.out.println("----------------------");

        System.out.printf("\nNilai Rata-rata: %.2f\n", rataRata);
        System.out.println("Nilai Tertinggi: " + tertinggi);
        System.out.println("Nilai Terendah : " + terendah);
        System.out.println("Jumlah Mahasiswa Lulus: " + jumlahLulus);
        System.out.println("Jumlah Mahasiswa di Atas Rata-rata: " + diAtasRata);

        System.out.println("=======================================");

        input.close();
    }
}