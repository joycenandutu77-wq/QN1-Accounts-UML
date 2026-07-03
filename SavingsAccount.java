public class SavingsAccount extends Account {
    private double rate;

    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (balance - amount < 0) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public void addInterest() {
        balance += balance * rate / 100.0;
    }

    @Override
    public String generateStatement() {
        return "Savings Account No: " + accountNo + " | Balance: UGX " + balance + " | Rate: " + rate + "%";
    }
}
