package Bai1_SS14_IOC_BE;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap vao mot so nguyen de kiem tra: ");

        try {
            int number = Integer.parseInt(scanner.nextLine().trim());

            if (number <= 0) {
                throw new Exception("So nhap vao phai lon hon 0. Khong hop le de kiem tra so nguyen to");
            }

            if (isPrime(number)) {
                System.out.println("Ket qua: " + number + " la so nguyen to.");
            } else {
                System.out.println("Ket qua: " + number + " khong phai la so nguyen to.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Loi: Du lieu ban nhap ko phai la so nguyen hop le");
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static boolean isPrime(int n) {
        if (n == 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
