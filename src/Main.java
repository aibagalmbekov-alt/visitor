import java.util.List;
public class Main {
    public static void main(String[] args) {
        List<BankAccount> accounts = List.of(
                new SavingsAccount("Aibek", 2000),
                new CreditAccount("Ilyias", 1500),
                new InvestmentAccount("Aldik", 3000)
        );
        AccountVisitor interestVisitor = new InterestVisitor();
        AccountVisitor reportVisitor = new ReportVisitor();

        System.out.println("Before Interest:");
        accounts.forEach(account -> account.accept(reportVisitor));
        accounts.forEach(account -> account.accept(interestVisitor));
        System.out.println("\nAfter Interest:");
        accounts.forEach(account -> account.accept(reportVisitor));
    }
}
