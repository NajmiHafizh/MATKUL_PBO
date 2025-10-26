package greenhydro;

import java.util.ArrayList;

public class ManajemenGaji {
    private final ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();

    public void tambahKaryawan(Karyawan karyawan) {
        daftarKaryawan.add(karyawan);
    }

    public void tampilkanTotalGaji() {
        System.out.println("=== DAFTAR GAJI KARYAWAN GREENHYDRO FARM ===\n");

        for (Karyawan k : daftarKaryawan) {
            String tipe = (k instanceof KaryawanKontrak) ? "Karyawan Kontrak" : "Karyawan Paruh Waktu";

            System.out.println("Nama          : " + k.getNama());
            System.out.println("NIP           : " + k.getNip());
            System.out.println("Alamat        : " + k.getAlamat());
            System.out.println("Tipe Karyawan : " + tipe);
            System.out.println("Total Gaji    : Rp" + String.format("%,.0f", k.hitungGaji()));
            System.out.println("-------------------------------------------");
        }
    }
}
