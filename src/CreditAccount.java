public class CreditAccount implements BankAccount {
    private final String ownerName;
    private double balance;
    public CreditAccount(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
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
    public void applyCreditFee(double fee) {
        balance -= fee;
    }
}
