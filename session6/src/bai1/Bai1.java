package bai1;

import java.util.*;

public class Bai1 {
    static double[] a = new double[1000];
    static int n = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("***********QUAN LY DIEM SV***********");
            System.out.println("1. Nhap danh sach diem");
            System.out.println("2. In danh sach diem");
            System.out.println("3. Tinh diem trung binh");
            System.out.println("4. Tim max va min");
            System.out.println("5. Dem dat va truot");
            System.out.println("6. Sap xep tang dan");
            System.out.println("7. Thong ke gioi va xuat sac");
            System.out.println("8. Thoat");
            System.out.print("Lua chon: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1: input(); break;
                case 2: print(); break;
                case 3: avg(); break;
                case 4: maxMin(); break;
                case 5: passFail(); break;
                case 6: sort(); break;
                case 7: stat(); break;
                case 8: return;
                default: System.out.println("Sai!");
            }
        }
    }

    static void input() {
        System.out.print("Nhap so SV: ");
        n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Diem SV " + (i+1) + ": ");
            a[i] = sc.nextDouble();
        }
    }

    static void print() {
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    static void avg() {
        double sum = 0;
        for (int i = 0; i < n; i++) sum += a[i];
        System.out.println("Diem TB: " + (n == 0 ? 0 : sum / n));
    }

    static void maxMin() {
        if (n == 0) return;
        double max = a[0], min = a[0];
        for (int i = 1; i < n; i++) {
            if (a[i] > max) max = a[i];
            if (a[i] < min) min = a[i];
        }
        System.out.println("Max: " + max + " | Min: " + min);
    }

    static void passFail() {
        int pass = 0, fail = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] >= 5) pass++;
            else fail++;
        }
        System.out.println("Dat: " + pass + " | Truot: " + fail);
    }

    static void sort() {
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] > a[j]) {
                    double tmp = a[i];
                    a[i] = a[j];
                    a[j] = tmp;
                }
            }
        }
        System.out.println("Da sap xep!");
    }

    static void stat() {
        int gioi = 0, xuatSac = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] >= 8) {
                gioi++;
                if (a[i] >= 9) xuatSac++;
            }
        }
        System.out.println("Gioi+: " + gioi + " | Xuat sac: " + xuatSac);
    }
}