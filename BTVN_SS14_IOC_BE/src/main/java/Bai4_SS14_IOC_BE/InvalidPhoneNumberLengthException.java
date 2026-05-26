package Bai4_SS14_IOC_BE;

public class InvalidPhoneNumberLengthException extends Exception {

    public InvalidPhoneNumberLengthException(String message) {
        super(message);
    }

    public static void validatePhoneNumber(String phone) throws InvalidPhoneNumberLengthException {
        if (phone.contains(" ")) {
            throw new InvalidPhoneNumberLengthException("Khong duoc chua khoang trang");
        }

        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException("Sai do dai");
        }

        if (!phone.matches("\\d+")) {
            throw new InvalidPhoneNumberLengthException("Chua ky tu khong hop le");
        }
    }
}