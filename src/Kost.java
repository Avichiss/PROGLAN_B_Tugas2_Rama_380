/**
 * Kelas yang mempresentasikan data sebuah kost
 */
class Kost {
    /**
     * Nama kost
     */
    private String namaKost;
    /**
     * Alamat kost
     */
    private String alamat;
    /**
     * Harga sewa per bulan
     */
    private double hargaPerBulan;

    /**
     * Kostruktor untuk membuat objek kost baru
     * @param namaKost nama kost
     * @param alamat alamat kost
     * @param hargaPerBulan harga sewa per bulan
     */
    public Kost(String namaKost, String alamat, double hargaPerBulan) {
        this.setNamaKost(namaKost);
        this.setAlamat(alamat);
        this.setHargaPerBulan(hargaPerBulan);
    }

    /**
     * @return nama kost
     */
    public String getNamaKost() {
        return namaKost;
    }

    /**
     * @param namaKost nama kost yang akan di set
     */
    public void setNamaKost(String namaKost) {
        this.namaKost = namaKost;
    }

    /**
     * @return alamat kost
     */
    public String getAlamat() {
        return alamat;
    }

    /**
     * @param alamat alamat kost yang akan di set
     */
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    /**
     * @return harga sewa per bulan
     */
    public double getHargaPerBulan() {
        return hargaPerBulan;
    }

    /**
     * @param hargaPerBulan harga sewa per bulan yang akan di set
     */
    public void setHargaPerBulan(double hargaPerBulan) {
        this.hargaPerBulan = hargaPerBulan;
    }
}