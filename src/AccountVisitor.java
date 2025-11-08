public interface AccountVisitor {
    void visit(SavingsAccount account);
    void visit(CreditAccount account);
    void visit(InvestmentAccount account);
}