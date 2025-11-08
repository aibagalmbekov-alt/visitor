public class InvestmentAccount implements BankAccount {
    private final String ownerName;
    private double balance;
    public InvestmentAccount(String ownerName, double balance) {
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
    public void applyInvestmentReturn(double percent) {
        balance += balance * percent;
    }
}
