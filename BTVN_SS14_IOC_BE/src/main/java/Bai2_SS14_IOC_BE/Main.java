package Bai2_SS14_IOC_BE;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> validNumbers = new ArrayList<>();

        int invalidCount = 0;

        System.out.println("Nhap vao danh sach cac chuoi (nhap 'exit' de dung nhap):");

        while (true) {
            System.out.print("Nhap chuoi: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            try {
                int number = Integer.parseInt(input);

                validNumbers.add(number);

            } catch (NumberFormatException e) {
                invalidCount++;
            }
        }

        System.out.println("So chuoi hop le: " + validNumbers.size());
        System.out.println("So chuoi khong hop le: " + invalidCount);
        System.out.println("Danh sach so nguyen hop le: " + validNumbers);

        scanner.close();
    }
}