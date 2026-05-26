package Bai4_SS14_IOC_BE;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nhap danh sach so dien thoai:");
        String input = scanner.nextLine();

        String[] phoneArray = input.split(",");

        ArrayList<String> validPhones = new ArrayList<>();
        ArrayList<String> invalidPhones = new ArrayList<>();

        for (String p : phoneArray) {
            String phone = p.trim();

            try {
                InvalidPhoneNumberLengthException.validatePhoneNumber(phone);

                validPhones.add(phone);

            } catch (InvalidPhoneNumberLengthException e) {
                invalidPhones.add("- " + phone + " : " + e.getMessage());
            }
        }

        System.out.println("So dien thoai hop le:");
        for (String vp : validPhones) {
            System.out.println("- " + vp);
        }

        System.out.println("So dien thoai khong hop le:");
        for (String ip : invalidPhones) {
            System.out.println(ip);
        }

        scanner.close();
    }
}
