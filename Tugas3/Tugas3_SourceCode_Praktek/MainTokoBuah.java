//NIM   : 13020240084
//Nama  : ZulFajrin
//Tanggal: 16 April 2026

import java.util.Scanner;

class Buah {
    private String nama;
    private double harga;
    private int stok;

    public Buah(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getInfo() {
        return nama + " Rp" + harga + " (stok:" + stok + ")";
    }

    public boolean tersedia(int qty) {
        if (stok >= qty) {
            stok -= qty;
            return true;
        }
        return false;
    }

    public double hitungTotal(int qty) {
        return harga * qty;
    }
}

public class MainTokoBuah {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Buah[] katalog = {
            new Buah("Apel", 15000, 10),
            new Buah("Jeruk", 12000, 8),
            new Buah("Mangga", 20000, 5)
        };

        double total = 0;
        int pilih;

        do {
            System.out.println("\nDaftar Buah:");
            for (int i = 0; i < katalog.length; i++) {
                System.out.println((i + 1) + ". " + katalog[i].getInfo());
            }

            System.out.print("Pilih (0=stop): ");
            pilih = sc.nextInt();

            if (pilih == 0) break;

            System.out.print("Jumlah (kg): ");
            int qty = sc.nextInt();

            if (katalog[pilih - 1].tersedia(qty)) {
                double harga = katalog[pilih - 1].hitungTotal(qty);
                total += harga;
                System.out.println("OK +Rp" + harga);
            } else {
                System.out.println("Stok tidak cukup!");
            }

        } while (true);

        System.out.println("Total: Rp" + total);
    }
}