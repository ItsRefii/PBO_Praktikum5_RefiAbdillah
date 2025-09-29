import model.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama Mahasiswa: ");
        String nama = input.nextLine();

        System.out.print("Masukkan NIM Mahasiswa: ");
        String nim = input.nextLine();

        Mahasiswa mahasiswa = new Mahasiswa(nama, nim);

        System.out.print("Masukkan Nilai UTS: ");
        double uts = input.nextDouble();

        System.out.print("Masukkan Nilai UAS: ");
        double uas = input.nextDouble();

        System.out.print("Masukkan Nilai Tugas: ");
        double tugas = input.nextDouble();

        System.out.print("Masukkan Nilai Kehadiran: ");
        double kehadiran = input.nextDouble();

        Nilai nilai = new Nilai(uts, uas, tugas, kehadiran);

        System.out.println("\n=== Data Mahasiswa ===");
        System.out.println("Nama Mahasiswa: " + mahasiswa.namaKamu());
        System.out.println("NIM Mahasiswa : " + mahasiswa.nimKamu());

        System.out.println("\n=== Nilai Mahasiswa ===");
        System.out.println("UTS                    : " + nilai.getUTS());
        System.out.println("UAS                    : " + nilai.getUAS());
        System.out.println("Tugas                  : " + nilai.getTugas());
        System.out.println("Kehadiran              : " + nilai.getKehadiran());
        System.out.printf("Nilai Akhir (Rata-rata): %.2f\n", nilai.hitungRataRata());
        System.out.println("Grade                  : " + nilai.grade());

    }
}
