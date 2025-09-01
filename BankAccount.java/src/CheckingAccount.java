public class CheckingAccount extends BankAccount {
    private double interestRate;

    // constructor
    public CheckingAccount(String firstName, String lastName, int accountID, double interestRate) {
        super(firstName, lastName, accountID); // call superclass constructor
        this.interestRate = interestRate;
    }

    // overdraft fee
    public void processWithdrawal(double amount) {
        double balance = getBalance();
        if (amount <= balance) {
            withdrawal(amount); // withdrawal
        } else {
            System.out.println("A $30 fee for overdraft has been placed on your account.");
            double overdraftBalance = balance - amount - 30;
            setBalance(overdraftBalance); // adjust balance directly
        }
    }

    // print account info including interest
    public void displayAccount() {
        accountSummary();
        System.out.println("Interest Rate: " + interestRate + "%");
    }

    // set and retrieve interest rate
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }
}
