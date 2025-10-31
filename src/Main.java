import java.util.Scanner;

/**
 * Kelas utama yang menjalankan program sistem manajamen kost
 * Masukkan input nama penyewa dan lama sewa, lalu menampilkan detail pembayaran.
 */
public class Main {
    /**
     * Metode utama untuk menjalankan program
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Kost kost1 = new Kost("Kost Damai", "Jl. Mawar No. 12", 800000);


        System.out.println("Sistem Manjamen Kost");
        System.out.print("Masukkan nama penyewa: ");
        String nama = input.nextLine();
        System.out.print("Masukkan lama sewa (bulan): ");
        int lama = input.nextInt();

        new Penyewa(nama, lama, kost1).tampilkanData();
    }
}
