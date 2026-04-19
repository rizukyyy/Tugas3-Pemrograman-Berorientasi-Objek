//NIM   : 13020240084
//Nama  : ZulFajrin
//Tanggal: 16 April 2026

import java.util.Scanner;

class KonversiWaktu {
    private long totalDetik;

    public KonversiWaktu(long totalDetik) {
        this.totalDetik = totalDetik;
    }

    public long getDetik() {
        return totalDetik % 60;
    }

    public long getMenit() {
        return (totalDetik / 60) % 60;
    }

    public long getJam() {
        return (totalDetik / 3600) % 24;
    }
}

public class MainKonversi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan total detik: ");
        long detik = sc.nextLong();

        KonversiWaktu k = new KonversiWaktu(detik);

        System.out.printf("Waktu: %02d:%02d:%02d\n",
                k.getJam(), k.getMenit(), k.getDetik());
    }
}