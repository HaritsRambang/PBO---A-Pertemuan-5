import java.util.ArrayList;

public class Mata_Kuliah {
    private String kode;
    private String nama;
    private int sks;
    private Dosen dosenPengampu;
    private String jadwal;
    private int kapasitas;
    private ArrayList<Mahasiswa> peserta;

    public Mata_Kuliah(String kode, String nama, int sks, Dosen dosenPengampu, String jadwal, int kapasitas) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.dosenPengampu = dosenPengampu;
        this.jadwal = jadwal;
        this.kapasitas = kapasitas;
        this.peserta = new ArrayList<>();
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }

    public Dosen getDosenPengampu() {
        return dosenPengampu;
    }

    public String getJadwal() {
        return jadwal;
    }

    public int getKapasitas() {
        return kapasitas;
    }

    public int getJumlahPeserta() {
        return peserta.size();
    }

    public boolean sudahTerdaftar(Mahasiswa m) {
        return peserta.contains(m);
    }

    public boolean daftarMahasiswa(Mahasiswa m) {
        if (getJumlahPeserta() >= kapasitas) {
            return false; // penuh
        }
        if (!peserta.contains(m)) {
            peserta.add(m);
            m.ambilMK(this);
            return true;
        }
        return false;
    }

    public void dropMahasiswa(Mahasiswa m) {
        peserta.remove(m);
        m.dropMK(this);
    }

    @Override
    public String toString() {
        // BAGIAN YANG DIPERBAIKI
        return kode + " - " + nama + " (" + sks + " SKS), Dosen: " + dosenPengampu.getNama() +
               ", Sisa Kapasitas: " + (kapasitas - getJumlahPeserta());
    }
}