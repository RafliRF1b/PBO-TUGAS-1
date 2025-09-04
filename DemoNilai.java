public class DemoNilai {
    public static void main(String[] args) {

        Nilai nl = new Nilai();
        nl.nim = "1234567";
        nl.nama = "Budi Santoso";
        nl.absen = 85;
        nl.tugas = 90;
        nl.uts = 78;
        nl.uas = 82;
        

        nl.hitungNilaiAkhir();
        System.out.println("\n=== DATA NILAI MAHASISWA ===");
        nl.CetakNilai();
    }
}