public class Test {
    public static void main(String[] args) {
        // CheckingAccount creation
        CheckingAccount myAccount = new CheckingAccount("Blake", "Cline", 1876, 1.5);

        // deposit
        myAccount.deposit(500);
        myAccount.displayAccount();
        System.out.println();

        // withdrawal
        myAccount.processWithdrawal(200);
        myAccount.displayAccount();
        System.out.println();

        // overdraft withdrawal
        myAccount.processWithdrawal(400); // This exceeds balance
        myAccount.displayAccount();
        System.out.println();

        // set and retrieve interest rate
        myAccount.setInterestRate(2.0);
        System.out.println("New Interest Rate: " + myAccount.getInterestRate() + "%");

        // personal info
        myAccount.setFirstName("Tony");
        myAccount.setLastName("Williams");
        myAccount.setAccountID(6454);

        // get info
        System.out.println("\nBank Member:");
        System.out.println("First Name: " + myAccount.getFirstName());
        System.out.println("Last Name: " + myAccount.getLastName());
        System.out.println("Bank Account ID: " + myAccount.getAccountID());

        System.out.println("\nAfter updating account:");
        myAccount.displayAccount();
    }
}
