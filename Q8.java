// WRITE THE CODE

// A class that cannot be put into a bad state
// Write a class BankAccount with a holder (String) and a balancePaise (long — never a double).
// a) A constructor taking the holder's name and an opening balance. It must reject a negative opening
// balance by throwing IllegalArgumentException.
// b) deposit(long paise) — rejects zero and negatives.
// c) withdraw(long paise) — rejects an amount larger than the balance.
// d) String summary() — takes no parameters and returns something like Riya | Rs 1500.00.
// e) There must be no way at all for code outside the class to make the balance negative. If there is, you
// have not finished.

class BankAccount {
    private String holder;
    private long balancePaise;

    BankAccount(String holder, long openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative");
        }

        this.holder = holder;
        this.balancePaise = openingBalance;
    }

    void deposit(long paise) {
        if (paise <= 0) {
            throw new IllegalArgumentException("Deposit must be greater than zero");
        }

        balancePaise += paise;
    }

    void withdraw(long paise) {
        if (paise > balancePaise) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        balancePaise -= paise;
    }

    String summary() {
        return String.format("%s | Rs %.2f", holder, balancePaise / 100.0);
    }
}

public class Q8 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Riya", 150000);

        System.out.println(account.summary());

        account.deposit(50000);
        System.out.println(account.summary());

        account.withdraw(20000);
        System.out.println(account.summary());
    }
}