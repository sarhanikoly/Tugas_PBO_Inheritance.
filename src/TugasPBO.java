import java.util.Scanner;
import java.util.ArrayList;

// Superclass sesuai materi Inheritance [cite: 8]
class Mahasiswa {
    String nim, nama;
    int nilai;

    public Mahasiswa(String nim, String nama, int nilai) {
        this.nim = nim;
        this.nama = nama;
        this.nilai = nilai;
    }
}

// Subclass menerapkan Pewarisan [cite: 8]
class NilaiMahasiswa extends Mahasiswa {
    String grade;
    String status;

    public NilaiMahasiswa(String nim, String nama, int nilai) {
        super(nim, nama, nilai);
        prosesGrade();
    }

    private void prosesGrade() {
        // Logika sesuai ketentuan PDF [cite: 12, 13, 14, 15, 16]
        if (nilai >= 80 && nilai <= 100) { grade = "A"; status = "lulus"; }
        else if (nilai >= 70 && nilai <= 79) { grade = "B"; status = "lulus"; }
        else if (nilai >= 60 && nilai <= 69) { grade = "C"; status = "lulus"; }
        else if (nilai >= 50 && nilai <= 59) { grade = "D"; status = "tidak lulus"; }
        else { grade = "E"; status = "tidak lulus"; }
    }
}

public class TugasPBO {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Wajib Class Scanner 
        ArrayList<NilaiMahasiswa> dataMhs = new ArrayList<>();
        
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = input.nextInt();
        input.nextLine(); // Membersihkan sisa Enter setelah input angka jumlah mahasiswa

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nData ke-" + (i + 1));
            System.out.print("NIM: "); 
            String nim = input.nextLine(); // Menggunakan nextLine agar bisa membaca spasi
            
            System.out.print("Nama: "); 
            String nama = input.nextLine(); // Sekarang bisa menerima nama panjang dengan spasi
            
            System.out.print("Nilai: "); 
            int nilai = input.nextInt();
            input.nextLine(); // Membersihkan sisa Enter setelah input nilai agar loop berikutnya lancar

            if (nilai < 0 || nilai > 100) {
                System.out.println("Input nilai anda salah"); // Notifikasi sesuai PDF [cite: 17]
            } else {
                dataMhs.add(new NilaiMahasiswa(nim, nama, nilai));
            }
        }

        // Output Layout sesuai contoh tabel [cite: 18, 19]
        System.out.println("\n--- HASIL DATA ---");
        double totalNilai = 0;
        int jmlLulus = 0, jmlGagal = 0;
        StringBuilder namaLulus = new StringBuilder();
        StringBuilder namaGagal = new StringBuilder();

        for (NilaiMahasiswa m : dataMhs) {
            System.out.println("NIM: " + m.nim);
            System.out.println("Nama: " + m.nama);
            System.out.println("Nilai: " + m.nilai);
            System.out.println("Grade: " + m.grade);
            System.out.println("===");
            
            totalNilai += m.nilai;
            if (m.status.equals("lulus")) {
                jmlLulus++;
                if (namaLulus.length() > 0) namaLulus.append(", ");
                namaLulus.append(m.nama);
            } else {
                jmlGagal++;
                if (namaGagal.length() > 0) namaGagal.append(", ");
                namaGagal.append(m.nama);
            }
        }

        System.out.println("\nJumlah Mahasiswa: " + dataMhs.size());
        System.out.println("Jumlah Mahasiswa yg Lulus: " + jmlLulus + " yaitu " + namaLulus);
        System.out.println("Jumlah Mahasiswa yg Tidak Lulus: " + jmlGagal + " yaitu " + namaGagal);
        
        if (dataMhs.size() > 0) {
            double rataRata = totalNilai / dataMhs.size();
            System.out.println("Rata-rata nilai mahasiswa adalah: " + rataRata); // Sesuai permintaan hitung rata-rata [cite: 10, 19]
        }
    }
}