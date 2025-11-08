public class InterestVisitor implements AccountVisitor {
    @Override
    public void visit(SavingsAccount account) {
        account.addInterest(0.03); // 3%
        System.out.println("Interest added to Savings Account of " + account.getOwnerName());
    }
    @Override
    public void visit(CreditAccount account) {
        account.applyCreditFee(10.0);
        System.out.println("Credit fee applied to " + account.getOwnerName());
    }
    @Override
    public void visit(InvestmentAccount account) {
        account.applyInvestmentReturn(0.05); // 5%
        System.out.println("Investment return added to " + account.getOwnerName());
    }
}
