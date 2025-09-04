public class Nilai {

    String nim;
    String nama;
    int absen;
    int tugas;
    int uts;
    int uas;
    int akhir;
    
    public Nilai() {
        System.out.println("Objek Nilai dibuat!");
    }
    
    // Method untuk menghitung nilai akhir
    public void hitungNilaiAkhir() {
        akhir = (int)((absen * 0.1) + (tugas * 0.2) + (uts * 0.3) + (uas * 0.4));
    }
    
    // Method untuk mencetak nilai
    public void CetakNilai() {
        System.out.println("NIM\t\t: " + nim);
        System.out.println("Nama\t\t: " + nama);
        System.out.println("Nilai Absen[10%]\t: " + absen);
        System.out.println("Nilai Tugas[20%]\t: " + tugas);
        System.out.println("Nilai UTS[30%]\t: " + uts);
        System.out.println("Nilai UAS[40%]\t: " + uas);
        System.out.println("Nilai Akhir\t: " + akhir);
    }
}