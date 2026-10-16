import java.util.HashMap;
import java.util.Map;

public class Problem01_BankAccountWithdrawalSystem {
    static abstract class Account {
        private final String id;
        private long balance;

        protected Account(String id, long initialBalance) {
            if (initialBalance <= 0) {
                throw new IllegalArgumentException(
                        "Initial balance must be positive.");
            }

            this.id = id;
            this.balance = initialBalance;
        }

        protected abstract long minimumAllowedBalance();

        protected abstract String rejectionReason();

        public final void withdraw(long amount) {
            if (amount <= 0) {
                System.out.println(
                        id + " rejected: amount must be positive");
                return;
            }

            if (amount > balance - minimumAllowedBalance()) {
                System.out.println(id + " rejected: "
                        + rejectionReason());
                return;
            }

            balance -= amount;
            System.out.println(id + " balance " + balance);
        }
    }

    static class Savings extends Account {
        public Savings(String id, long initialBalance) {
            super(id, initialBalance);
        }

        @Override
        protected long minimumAllowedBalance() {
            return 1000;
        }

        @Override
        protected String rejectionReason() {
            return "minimum balance 1000";
        }
    }

    static class Current extends Account {
        public Current(String id, long initialBalance) {
            super(id, initialBalance);
        }

        @Override
        protected long minimumAllowedBalance() {
            return -5000;
        }

        @Override
        protected String rejectionReason() {
            return "overdraft limit 5000";
        }
    }

    static class Bank {
        private final Map<String, Account> accounts = new HashMap<>();

        public void addAccount(String id, Account account) {
            if (accounts.containsKey(id)) {
                throw new IllegalArgumentException(
                        "Account ID already exists.");
            }

            accounts.put(id, account);
        }

        public void withdraw(String id, long amount) {
            Account account = accounts.get(id);

            if (account == null) {
                System.out.println("Account not found");
                return;
            }

            account.withdraw(amount);
        }
    }

    public static void main(String[] args) {
        Bank bank = new Bank();

        bank.addAccount("S1", new Savings("S1", 5000));
        bank.withdraw("S1", 4500);

        bank.addAccount("C1", new Current("C1", 2000));
        bank.withdraw("C1", 6000);

        bank.withdraw("S1", 3000);
        bank.withdraw("C1", 2000);
    }
}