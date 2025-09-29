public class Main {
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa("Bunda Rahma", "M001", "NIM123", "Teknik Informatika");
        Mahasiswa mhs2 = new Mahasiswa("Khomarun", "M002", "NIM456", "Sistem Informasi Bisnis");
        Mahasiswa mhs3 = new Mahasiswa("Jooookowieee", "M003", "NIM789", "Teknik Informatika");
        Dosen dosen1 = new Dosen("Dr. Budi RM Padang Roda Baru", "D001", "NIP456", "Teknik Informatika");
    
        TataTertib tt1 = new TataTertib("Tidak boleh merokok daging di area kampus", "Peringatan tertulis");
        TataTertib tt2 = new TataTertib("Wajib memakai KATELPAK", "Denda Rp 50.000");
        TataTertib tt3 = new TataTertib("Tidak boleh terlambat masuk kelas lebih dari 15 menit setelah jam masuk", "Pengurangan nilai kehadiran");
        TataTertib tt4 = new TataTertib("Dilarang membawa ayam geprek ke kelas", "Hasur membelikan ayam geprek selama seminggu ke Fajar");

        SistemInformasiTataTertib sistem = new SistemInformasiTataTertib();
        Pelanggaran pelanggaran1 = new Pelanggaran(mhs1, tt1, "2024-01-15");
        Pelanggaran pelanggaran2 = new Pelanggaran(mhs2, tt2, "2024-01-16");
        Pelanggaran pelanggaran3 = new Pelanggaran(mhs1, tt3, "2024-01-17");
        Pelanggaran pelanggaran4 = new Pelanggaran(dosen1, tt4, "2024-01-18");
        Pelanggaran pelanggaran5 = new Pelanggaran(dosen1, tt1, "2024-01-19");

        System.out.println("\n");
        sistem.catatPelanggaran(pelanggaran1);
        sistem.catatPelanggaran(pelanggaran2);
        sistem.catatPelanggaran(pelanggaran3);
        sistem.catatPelanggaran(pelanggaran4);
        sistem.catatPelanggaran(pelanggaran5);

        System.out.println("\n");
        Pelanggaran[] semuaPelanggaran = {pelanggaran1, pelanggaran2, pelanggaran3, pelanggaran4, pelanggaran5};
        sistem.lihatRiwayatPelanggaran(mhs1, semuaPelanggaran);
        sistem.lihatRiwayatPelanggaran(mhs2, semuaPelanggaran);
        sistem.lihatRiwayatPelanggaran(mhs3, semuaPelanggaran);
        sistem.lihatRiwayatPelanggaran(dosen1, semuaPelanggaran);
    }
}
