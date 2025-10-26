package greenhydro;

public class Main {
    public static void main(String[] args) {
        ManajemenGaji manajemen = new ManajemenGaji();

        // Karyawan Kontrak
        KaryawanKontrak kontrak1 = new KaryawanKontrak("Andi Pratama", "K001", "Samarinda", 4_000_000, 500_000);
        KaryawanKontrak kontrak2 = new KaryawanKontrak("Dewi Lestari", "K002", "Balikpapan", 4_500_000, 700_000);
        KaryawanKontrak kontrak3 = new KaryawanKontrak("Rudi Hartono", "K003", "Tenggarong", 3_800_000, 600_000);

        // Karyawan Paruh Waktu
        KaryawanParuhWaktu paruh1 = new KaryawanParuhWaktu("Budi Santoso", "P001", "Samarinda", 80, 50_000);
        KaryawanParuhWaktu paruh2 = new KaryawanParuhWaktu("Siti Aminah", "P002", "Kutai Kartanegara", 100, 45_000);

        // Tambahkan ke daftar
        manajemen.tambahKaryawan(kontrak1);
        manajemen.tambahKaryawan(kontrak2);
        manajemen.tambahKaryawan(kontrak3);
        manajemen.tambahKaryawan(paruh1);
        manajemen.tambahKaryawan(paruh2);

        // Tampilkan hasil gaji semua karyawan
        manajemen.tampilkanTotalGaji();
    }
}
