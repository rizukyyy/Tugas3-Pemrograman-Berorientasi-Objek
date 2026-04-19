//NIM   : 13020240084
//Nama  : ZulFajrin
//Tanggal: 16 April 2026

import java.util.Scanner;

class Kalkulator {
    private double angka1, angka2;
    private char operator;

    public Kalkulator(double a1, double a2, char op) {
        this.angka1 = a1;
        this.angka2 = a2;
        this.operator = op;
    }

    public double tambah() {
        return angka1 + angka2;
    }

    public double kurang() {
        return angka1 - angka2;
    }

    public double kali() {
        return angka1 * angka2;
    }

    public double bagi() {
        if (angka2 == 0) {
            System.out.println("Error: pembagian dengan nol!");
            return 0;
        }
        return angka1 / angka2;
    }
}

public class MainKalkulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char lagi;

        do {
            System.out.print("Masukkan angka1: ");
            double a1 = sc.nextDouble();

            System.out.print("Masukkan angka2: ");
            double a2 = sc.nextDouble();

            System.out.print("Operator (+,-,*,/): ");
            char op = sc.next().charAt(0);

            Kalkulator k = new Kalkulator(a1, a2, op);
            double hasil = 0;

            switch (op) {
                case '+': hasil = k.tambah(); break;
                case '-': hasil = k.kurang(); break;
                case '*': hasil = k.kali(); break;
                case '/': hasil = k.bagi(); break;
                default: System.out.println("Operator tidak dikenal");
            }

            System.out.printf("Hasil: %.2f %c %.2f = %.2f\n", a1, op, a2, hasil);

            System.out.print("Hitung lagi? (y/n): ");
            lagi = sc.next().charAt(0);

        } while (lagi == 'y');
    }
}