public interface BankAccount {
    void accept(AccountVisitor visitor);
    String getOwnerName();
    double getBalance();
}
