package bai2;

import java.util.Scanner;

public class Bai2 {
    static String name = "", email = "", phone = "", password = "";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("*********** QUAN LY NGUOI DUNG ***********");
            System.out.println("1. Nhap thong tin");
            System.out.println("2. Chuan hoa ho ten");
            System.out.println("3. Kiem tra email");
            System.out.println("4. Kiem tra so dien thoai");
            System.out.println("5. Kiem tra mat khau");
            System.out.println("6. Thoat");
            System.out.print("Lua chon: ");

            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {
                case 1: input(); break;
                case 2: normalizeName(); break;
                case 3: checkEmail(); break;
                case 4: checkPhone(); break;
                case 5: checkPassword(); break;
                case 6: return;
                default: System.out.println("Sai!");
            }
        }
    }

    static void input() {
        System.out.print("Nhap ho ten: ");
        name = sc.nextLine();

        System.out.print("Nhap email: ");
        email = sc.nextLine();

        System.out.print("Nhap sdt: ");
        phone = sc.nextLine();

        System.out.print("Nhap mat khau: ");
        password = sc.nextLine();
    }

    static void normalizeName() {
        String[] parts = name.trim().toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String p : parts) {
            sb.append(Character.toUpperCase(p.charAt(0)))
                    .append(p.substring(1))
                    .append(" ");
        }
        name = sb.toString().trim();
        System.out.println("Ten sau chuan hoa: " + name);
    }

    static void checkEmail() {
        String regex = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$";
        System.out.println(email.matches(regex) ? "Email hop le" : "Email khong hop le");
    }

    static void checkPhone() {
        String regex = "^(03|05|07|08|09)\\d{8}$";
        System.out.println(phone.matches(regex) ? "SDT hop le" : "SDT khong hop le");
    }

    static void checkPassword() {
        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$!%])[A-Za-z\\d@#$!%]{8,}$";
        System.out.println(password.matches(regex) ? "Mat khau hop le" : "Mat khau khong hop le");
    }
}
