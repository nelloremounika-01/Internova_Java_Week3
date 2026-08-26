class BankAccount {
    String accountHolderName;
    long accountNumber;
    double balance;

    static int totalAccounts = 0;

    BankAccount(String accountHolderName, long accountNumber, double balance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;

        totalAccounts++;
    }

    void display() {
        System.out.println("Account Holder Name : " + accountHolderName);
        System.out.println("Account Number      : " + accountNumber);
        System.out.println("Balance             : " + balance);
        System.out.println();
    }

    public static void main(String[] args) {
        BankAccount account1 =
                new BankAccount("N. Mounika", 1001, 25000);

        BankAccount account2 =
                new BankAccount("Priya", 1002, 30000);

        BankAccount account3 =
                new BankAccount("Keerthana", 1003, 45000);

        System.out.println("----- Account Details -----");

        account1.display();
        account2.display();
        account3.display();

        System.out.println("Total Number of Accounts: "
                + BankAccount.totalAccounts);
    }
}