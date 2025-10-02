import java.util.ArrayList;

public class Mahasiswa {
    private String nama;
    private String nrp;
    private ArrayList<Mata_Kuliah> daftarMK;

    public Mahasiswa(String nama, String nrp) {
        this.nama = nama;
        this.nrp = nrp;
        this.daftarMK = new ArrayList<>();
    }

    public String getNama() {
        return nama;
    }

    public String getNrp() {
        return nrp;
    }

    public ArrayList<Mata_Kuliah> getDaftarMK() {
        return daftarMK;
    }

    public void ambilMK(Mata_Kuliah mk) {
        daftarMK.add(mk);
    }

    public void dropMK(Mata_Kuliah mk) {
        daftarMK.remove(mk);
    }

    public boolean sudahAmbil(Mata_Kuliah mk) {
        return daftarMK.contains(mk);
    }

    public void tampilkanHistori() {
        System.out.println("\n+---------------------------------------+");
        System.out.println("|      KARTU RENCANA STUDI (KRS)        |");
        System.out.println("+---------------------------------------+");
        System.out.println(" Mahasiswa: " + nama);
        System.out.println(" NRP      : " + nrp);
        System.out.println("-----------------------------------------");

        if (daftarMK.isEmpty()) {
            System.out.println("  (Belum ada mata kuliah yang diambil)");
        } else {
            int no = 1;
            for (Mata_Kuliah mk : daftarMK) {
                System.out.println(no + ". " + mk.getKode() + " - " + mk.getNama() +
                                   " | Dosen: " + mk.getDosenPengampu().getNama() +
                                   " | Jadwal: " + mk.getJadwal());
                no++;
            }
        }
        System.out.println("-----------------------------------------");
    }

    @Override
    public String toString() {
        return nama + " (" + nrp + ")";
    }
}