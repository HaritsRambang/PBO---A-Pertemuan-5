import java.util.*;

public class Sistem {
    private static ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();
    private static Mata_Kuliah[] daftarMK = new Mata_Kuliah[3]; // langsung inisialisasi array

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Data awal dosen
        Dosen d1 = new Dosen("Fajar Baskoro", "19700001");
        Dosen d2 = new Dosen("Bagus Jati Santoso", "19700002");
        Dosen d3 = new Dosen("Hilmil Muchtar Aditya", "19700003");

        // Data awal mata kuliah
        daftarMK[0] = new Mata_Kuliah("IF101", "Pemrograman Berorientasi Objek", 3, d1, "Selasa 10.00-12.00", 1);
        daftarMK[1] = new Mata_Kuliah("IF102", "Keamanan Informasi", 3, d2, "Kamis 07.00-9.00", 2);
        daftarMK[2] = new Mata_Kuliah("IF103", "Pemodelan & Simulasi", 3, d3, "Kamis 10.00-12.00", 3);

        boolean running = true;
        while (running) {
            System.out.println("\n+-------------------------------------------+");
            System.out.println("|   SELAMAT DATANG DI PORTAL AKADEMIK       |");
            System.out.println("+-------------------------------------------+");
            System.out.println("| [1] Masuk / Registrasi Akun Mahasiswa     |");
            System.out.println("| [2] Tutup Portal                        |");
            System.out.println("+-------------------------------------------+");
            System.out.print(">> Pilihan Anda: ");
            int menu = sc.nextInt(); sc.nextLine();

            if (menu == 1) {
                Mahasiswa user = loginMahasiswa(sc);
                if (user != null) {
                    menuMahasiswa(sc, user);
                }
            } else if (menu == 2) {
                running = false;
                System.out.println("\nTerima kasih telah menggunakan sistem ini. Sampai jumpa!");
            } else {
                System.out.println("Pilihan tidak ditemukan. Silakan coba lagi.");
            }
        }

        sc.close();
    }

    private static Mahasiswa loginMahasiswa(Scanner sc) {
        System.out.println("\n---[ Halaman Login Mahasiswa ]---");
        System.out.print("Nama Lengkap : ");
        String nama = sc.nextLine();
        System.out.print("NRP          : ");
        String nrp = sc.nextLine();

        // Cari mahasiswa yang sudah ada
        for (Mahasiswa m : daftarMahasiswa) {
            if (m.getNrp().equals(nrp)) {
                System.out.println("\nLogin sukses! Halo kembali, " + m.getNama() + "!");
                return m;
            }
        }

        // Kalau belum ada → buat baru
        Mahasiswa baru = new Mahasiswa(nama, nrp);
        daftarMahasiswa.add(baru);
        System.out.println("\nRegistrasi berhasil! Selamat bergabung, " + nama + "!");
        return baru;
    }

    private static void menuMahasiswa(Scanner sc, Mahasiswa mhsLogin) {
        int pilihan = 0;
        while (pilihan != 5) {
            System.out.println("\n========================================");
            System.out.println("  Menu Akademik - " + mhsLogin.getNama());
            System.out.println("========================================");
            System.out.println(" [1] Tambah Mata Kuliah (Ambil)");
            System.out.println(" [2] Hapus Mata Kuliah (Drop)");
            System.out.println(" [3] Lihat Semua Penawaran Mata Kuliah");
            System.out.println(" [4] Cek FRS & Histori Saya");
            System.out.println(" [5] Kembali ke Menu Utama (Logout)");
            System.out.println("----------------------------------------");
            System.out.print(">> Pilihan Anda: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1: // ambil MK
                    System.out.println("\n---[ Penawaran Mata Kuliah Tersedia ]---");
                    for (int i = 0; i < daftarMK.length; i++) {
                        System.out.println((i+1) + ". " + daftarMK[i]);
                    }
                    System.out.print("Pilih nomor MK yang akan diambil: ");
                    int ambil = sc.nextInt(); sc.nextLine();
                    if (ambil >= 1 && ambil <= daftarMK.length) {
                        Mata_Kuliah mk = daftarMK[ambil-1];
                        if (mhsLogin.sudahAmbil(mk)) {
                            System.out.println("-> INFO: Anda sudah terdaftar di mata kuliah ini.");
                        } else {
                            boolean ok = mk.daftarMahasiswa(mhsLogin);
                            if (ok) {
                                System.out.println("-> SUKSES: Mata kuliah '" + mk.getNama() + "' telah ditambahkan.");
                            } else {
                                System.out.println("-> GAGAL: Kelas untuk '" + mk.getNama() + "' sudah penuh.");
                            }
                        }
                    }
                    break;

                case 2: // drop MK
                    if (mhsLogin.getDaftarMK().isEmpty()) {
                        System.out.println("\n-> Anda belum mengambil mata kuliah apapun.");
                    } else {
                        System.out.println("\n---[ Mata Kuliah di FRS Anda ]---");
                        for (int i = 0; i < mhsLogin.getDaftarMK().size(); i++) {
                            Mata_Kuliah mk = mhsLogin.getDaftarMK().get(i);
                            System.out.println((i+1) + ". " + mk);
                        }
                        System.out.print("Pilih nomor MK yang akan dihapus: ");
                        int drop = sc.nextInt(); sc.nextLine();
                        if (drop >= 1 && drop <= mhsLogin.getDaftarMK().size()) {
                            Mata_Kuliah mk = mhsLogin.getDaftarMK().get(drop-1);
                            mk.dropMahasiswa(mhsLogin);
                            System.out.println("-> SUKSES: Mata kuliah '" + mk.getNama() + "' telah dihapus.");
                        }
                    }
                    break;

                case 3: // list MK
                    System.out.println("\n---[ Daftar Semua Mata Kuliah ]---");
                    for (Mata_Kuliah mk : daftarMK) {
                        System.out.println("* " + mk);
                    }
                    break;

                case 4: // histori
                    mhsLogin.tampilkanHistori();
                    break;

                case 5:
                    System.out.println("\nAnda telah logout. Kembali ke menu utama...");
                    break;

                default:
                    System.out.println("Pilihan tidak ditemukan.");
            }
        }
    }
}