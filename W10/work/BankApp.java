package W10.work;


public class BankApp {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount(1001, "sunny", 42000);
        CurrentAccount current = new CurrentAccount(2001, "Bobby", 75000);

        System.out.println(savings);
        System.out.println("Savings Interest: " + savings.calculateInterest());
        System.out.println("Savings Interest (Custom Rate): " + savings.calculateInterest(0.06));

        System.out.println(current);
        System.out.println("Current Interest: " + current.calculateInterest());
        System.out.println("Current Interest (Custom Rate): " + current.calculateInterest(0.04));
    }
}