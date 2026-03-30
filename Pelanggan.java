package MODUL2BAB4;

public class Pelanggan {
    private String nomorPelanggan;
    private String nama;
    private double saldo;
    private String pin;
    private int kesalahanAutentikasi;
    private boolean isTerblokir;
    private final double SALDO_MINIMAL = 10000;

    public Pelanggan(String nomorPelanggan, String nama, double saldo, String pin) {
        this.nomorPelanggan = nomorPelanggan;
        this.nama = nama;
        this.saldo = saldo;
        this.pin = pin;
        this.kesalahanAutentikasi = 0;
        this.isTerblokir = false;
    }

    // Getter (Akses baca saja, tidak bisa diubah langsung dari luar)
    public String getNomorPelanggan() { return nomorPelanggan; }
    public String getNama() { return nama; }
    public double getSaldo() { return saldo; }
    public boolean isTerblokir() { return isTerblokir; }

    // Logika Autentikasi PIN
    public boolean autentikasi(String pinInput) {
        if (isTerblokir) {
            System.out.println("Akun Anda telah diblokir.");
            return false;
        }

        if (this.pin.equals(pinInput)) {
            kesalahanAutentikasi = 0; // Reset jika benar
            return true;
        } else {
            kesalahanAutentikasi++;
            System.out.println("PIN Salah! Percobaan ke-" + kesalahanAutentikasi);
            if (kesalahanAutentikasi >= 3) {
                isTerblokir = true;
                System.out.println("Akun Anda telah DIBLOKIR secara otomatis.");
            }
            return false;
        }
    }

    // Logika Transaksi Pembelian
    public void beli(double nominal) {
        if (isTerblokir) return;

        double cashback = hitungCashback(nominal);
        double totalBayar = nominal - cashback;

        if (this.saldo - totalBayar < SALDO_MINIMAL) {
            System.out.println("TRANSAKSI GAGAL: Saldo akhir tidak boleh kurang dari Rp10.000.");
        } else {
            this.saldo -= totalBayar;
            System.out.println("--- Transaksi Berhasil ---");
            System.out.println("Nominal Belanja : Rp" + nominal);
            System.out.println("Cashback        : Rp" + cashback);
            System.out.println("Total Potong    : Rp" + totalBayar);
            System.out.println("Sisa Saldo      : Rp" + this.saldo);
        }
    }

    // Logika Top Up
    public void topUp(double nominal) {
        if (isTerblokir) return;
        this.saldo += nominal;
        System.out.println("Top Up Berhasil! Saldo sekarang: Rp" + this.saldo);
    }

    // Logika Internal Penentuan Cashback
    private double hitungCashback(double nominal) {
        String jenis = nomorPelanggan.substring(0, 2);
        double persen = 0;

        if (jenis.equals("38")) { // Silver
            if (nominal > 1000000) persen = 0.05;
        } else if (jenis.equals("56")) { // Gold
            persen = (nominal > 1000000) ? 0.07 : 0.02;
        } else if (jenis.equals("74")) { // Platinum
            persen = (nominal > 1000000) ? 0.10 : 0.05;
        }
        
        return nominal * persen;
    }
}