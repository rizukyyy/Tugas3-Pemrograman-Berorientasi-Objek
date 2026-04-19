//NIM   : 13020240084
//Nama  : ZulFajrin
//Tanggal: 16 April 2026

import java.util.Scanner;

class Mahasiswa {
    private String nama, nim;
    private int jumlahMK;
    private int[] nilai;

    public Mahasiswa(String nama, String nim, int jumlahMK) {
        this.nama = nama;
        this.nim = nim;
        this.jumlahMK = jumlahMK;
        nilai = new int[jumlahMK];
    }

    public void inputNilai(Scanner sc) {
        for (int i = 0; i < jumlahMK; i++) {
            System.out.print("Nilai MK-" + (i + 1) + ": ");
            nilai[i] = sc.nextInt();
        }
    }

    public double hitungRata() {
        int total = 0;
        for (int i = 0; i < jumlahMK; i++) {
            total += nilai[i];
        }
        return (double) total / jumlahMK;
    }

    public char getGrade() {
        double avg = hitungRata();
        if (avg >= 85) return 'A';
        else if (avg >= 75) return 'B';
        else if (avg >= 60) return 'C';
        else return 'D';
    }

    public boolean lulus() {
        return hitungRata() >= 60;
    }

    public void tampilRapor() {
        System.out.println("\n=== RAPOR ===");
        System.out.println("Nama: " + nama);
        System.out.println("NIM : " + nim);

        for (int i = 0; i < jumlahMK; i++) {
            System.out.println("MK-" + (i + 1) + " : " + nilai[i]);
        }

        System.out.printf("Rata-rata: %.2f\n", hitungRata());
        System.out.println("Grade: " + getGrade());
        System.out.println("Lulus: " + lulus());
    }
}

public class MainMahasiswa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama: ");
        String nama = sc.nextLine();

        System.out.print("NIM: ");
        String nim = sc.nextLine();

        System.out.print("Jumlah MK: ");
        int jml = sc.nextInt();

        Mahasiswa m = new Mahasiswa(nama, nim, jml);
        m.inputNilai(sc);
        m.tampilRapor();
    }
}