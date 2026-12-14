//FEE PAYMENT VALIDATOR

import java.util.Scanner;

public class Problem3 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int id = readInt("ENTER STUDENT ID: ");
        System.out.print("ENTER STUDENT NAME: ");
        String name = sc.nextLine();
        double fee = readDouble("ENTER COURSE FEE: ");
        double paid = readDouble("HOW MUCH AMOUNT PAID? : ");

        payment p = new payment();
        try {

            p.payment2(fee, paid);

            double balance = calculateBalance(fee, paid);

            displayReceipt(id, name, fee, paid, balance);

        } catch (InvalidPaymentException e) {

            System.out.println("ERROR: " + e.getMessage());
        }
        sc.close();
    }

    static int readInt(String message) {
        while (true) {
            try {

                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("PLEASE ENTER NUMBERS ONLY");
            }
        }
    }

    static double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine());
                if (Double.isFinite(value)) {
                    return value;
                }
                System.out.println("PLEASE ENTER A VALID NUMBER");
            } catch (NumberFormatException e) {
                System.out.println("PLEASE ENTER NUMBERS ONLY");
            }
        }
    }

    static double calculateBalance(double fee, double paid) {
        return fee - paid;
    }

    static void displayReceipt(int id, String name,
            double fee, double paid,
            double balance) {

        System.out.println("\n----- PAYMENT RECEIPT -----");

        System.out.println("STUDENT ID: " + id);
        System.out.println("STUDENT NAME: " + name);
        System.out.println("COURSE FEE: " + fee);
        System.out.println("AMOUNT PAID: " + paid);

        System.out.println("REMAINING BALANCE: " + balance);

        if (paid == fee) {
            System.out.println("STATUS: PAID");
        } else if (paid < fee) {
            System.out.println("STATUS: PARTIALLY PAID");
        } else {
            System.out.println("STATUS: PENDING");
        }
    }
}

class InvalidPaymentException extends Exception {
    public InvalidPaymentException(String message) {
        super(message);
    }
}

class payment {
    public void payment2(double fee, double paid)
            throws InvalidPaymentException {
        if (fee < 0) {
            throw new InvalidPaymentException(
                    "FEE CANNOT BE NEGATIVE");
        }
        if (paid < 0) {
            throw new InvalidPaymentException(
                    "PAYMENT CANNOT BE NEGATIVE");
        }
        if (paid == 0) {
            throw new InvalidPaymentException(
                    "ZERO PAYMENT");
        }
        if (paid > fee) {
            throw new InvalidPaymentException(
                    "FEES PAID CANNOT BE GREATER THAN COURSE FEE");
        }
    }
}
