import java.util.*;

class Validatepin {
    boolean check(int pin) {
        if (pin >= 1111 && pin <= 9999) {
            return true;
        } else {
            return false;
        }
    }
}

class Transaction {
    int withdraw(int wd_amt, int total_amt) {
        if (wd_amt > 0 && wd_amt % 100 == 0) {
            if (wd_amt <= total_amt) {
                total_amt = total_amt - wd_amt;
                System.out.println("with drawn amount: " + wd_amt);
                System.out.println("Balanaced amount: " + total_amt);
                System.out.println("Transaction completed successfully");
            } else {
                System.out.println("Insufficient Balance");
            }
        } else {
            System.out.println("Invalid input");
        }
        return total_amt;
    }

    int payment(float p_amt, int total_amt) {
        if (p_amt > 0 && p_amt <= (float) total_amt) {
            total_amt = (int) (total_amt - p_amt);
            System.out.println("balance amount : " + total_amt);
            System.out.println("payment successful");
        } else {
            System.out.println("Insufficient Balance");
        }
        return total_amt;
    }

    int deposite(int d_amt, int total_amt) {
        if (d_amt > 0 && d_amt % 100 == 0) {
            total_amt = total_amt + d_amt;
            System.out.println("deposited amount: " + d_amt);
            System.out.println("Balanaced amount: " + total_amt);
            System.out.println("Transaction completed successfully");
        } else {
            System.out.println("Invalid input");
        }
        return total_amt;
    }
}

public class bankbalance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Validatepin c = new Validatepin();
        int count = 0;
        System.out.print("Enter pin number: ");
        for (int i = 0; i < 3; i++) {
            int pin = sc.nextInt();
            if (c.check(pin)) {
                break;
            } else {
                if (i < 2)
                    System.out.print("Enter again: ");
                count++;
            }
        }
        if (count == 3) {
            System.out.println("Transaction had been blocked");
            return;
        }
        Transaction t = new Transaction();
        boolean x;
        System.out.print("Enter total amount: ");
        int total_amt = sc.nextInt();
        do {
            System.out.println("\n1. Withdraw\n2. Payment\n3. Deposit");
            System.out.print("enter choice: ");
            int ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("Enter the amount to be withdrawn:");
                    int wd_amt = sc.nextInt();
                    total_amt = t.withdraw(wd_amt, total_amt);
                    break;
                case 2:
                    System.out.println("Enter the amount to be paid:");
                    float p_amt = sc.nextFloat();
                    total_amt = t.payment(p_amt, total_amt);
                    break;
                case 3:
                    System.out.println("Enter the amount to be deposited:");
                    int d_amt = sc.nextInt();
                    total_amt = t.deposite(d_amt, total_amt);
                    break;
                default:
                    System.out.println("Invalid input");
            }
            System.out.println("If you want to do another transaction enter true otherwise false");
            x = sc.nextBoolean();
        } while (x);
    }
}
