/**
 * Kelas yang mempresentasikan penyewakost
 * Mengimplementasikan interface sewa untuk menghitung total pembayaran
 */
class Penyewa implements Sewa {
    /**
     * Diskon sewa
     */
    public static final double DISKON_SEWA = 0.1;
    /**
     * Nama penyewa
     */
    public String nama;
    /**
     * Lama sewa
     */
    public int lamaSewa;
    /**
     * Objek kost
     */
    public Kost kost;

    /**
     * Konsttruktor untuk membuat objek penyewa baru
     * @param nama nama penyewa
     * @param lamaSewa lama sewa dalam bulan
     * @param kost objek kost yang disewa
     */
    public Penyewa(String nama, int lamaSewa, Kost kost) {
        this.nama = nama;
        this.lamaSewa = lamaSewa;
        this.kost = kost;
    }

    /**
     * Menghitung total pembayaran dengan diskon jika lama sewa lebih dari 6 bulan
     * @return total pembayaran akhir
     */
    @Override
    public double hitungTotalPembayaran() {
        double total = totalBayar();
        if (lamaSewa > 6) {
            total = total - (total * DISKON_SEWA);
        }
        return total;
    }

    /**
     * Menghituung total sebelum diskon
     * @return total harga sewa
     */
    private double totalBayar() {
        return kost.getHargaPerBulan() * lamaSewa;
    }

    /**
     * Menampilkan data penyewa dan total pembayaran ke layar
     */
    public void tampilkanData() {
        System.out.println("Nama Penyewa: " + nama);
        System.out.println("Nama Kost: " + kost.getNamaKost());
        System.out.println("Alamat Kost: " + kost.getAlamat());
        System.out.println("Lama Sewa: " + lamaSewa + " bulan");
        System.out.println("Total Bayar: " + hitungTotalPembayaran());
    }
}