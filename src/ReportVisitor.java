public class ReportVisitor implements AccountVisitor {
    @Override
    public void visit(SavingsAccount account) {
        System.out.println("[SAVINGS] Owner: " + account.getOwnerName() +
                ", Balance: " + account.getBalance());
    }
    @Override
    public void visit(CreditAccount account) {
        System.out.println("[CREDIT] Owner: " + account.getOwnerName() +
                ", Balance: " + account.getBalance());
    }
    @Override
    public void visit(InvestmentAccount account) {
        System.out.println("[INVESTMENT] Owner: " + account.getOwnerName() +
                ", Balance: " + account.getBalance());
    }
}
