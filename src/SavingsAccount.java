public class SavingsAccount implements BankAccount {
    private final String ownerName;
    private double balance;
    public SavingsAccount(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }
    public void deposit(double amount) {
        balance += amount;
    }

    @Override
    public void accept(AccountVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String getOwnerName() {
        return ownerName;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    public void addInterest(double rate) {
        balance += balance * rate;
    }
}
