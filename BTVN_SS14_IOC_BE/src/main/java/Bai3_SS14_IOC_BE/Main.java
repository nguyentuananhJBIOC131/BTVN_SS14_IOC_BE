package Bai3_SS14_IOC_BE;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long balance = 1000000;
        final long MIN_BALANCE = 50000;

        System.out.println("CHUONG TRINH ATM");
        System.out.println("So du hien tai: " + balance + " VNĐ");
        System.out.print("Nhap so tien ban muon rut: ");

        try {
            long amount = Long.parseLong(scanner.nextLine().trim());

            if (amount <= 0) {
                System.out.println("Loi: So tien rut phai lon hon 0");
            }
            else if (amount > balance) {
                System.out.println("Lỗi: So tien rut phai vuot so du!");
            }
            else if (balance - amount < MIN_BALANCE) {
                System.out.println("Loi: Tai khoan phai duy tri so du toi thieu la 50.000 dong");
            }
            else {
                balance -= amount;
                System.out.println("Giao dich thanh cong");
                System.out.println("So tien da rut: " + amount + " VNĐ");
                System.out.println("So du con lai trong tai khoan: " + balance + " VNĐ");
            }

        } catch (NumberFormatException e) {
            System.out.println("Loi: Vui long nhap 1 so hop le");
        } finally {
            scanner.close();
        }
    }
}