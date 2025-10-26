package greenhydro;

public abstract class Karyawan {
    private final String nama;
    private final String nip;
    private final String alamat;

    public Karyawan(String nama, String nip, String alamat) {
        this.nama = nama;
        this.nip = nip;
        this.alamat = alamat;
    }

    public String getNama() { return nama; }
    public String getNip() { return nip; }
    public String getAlamat() { return alamat; }

    public abstract double hitungGaji();
}
