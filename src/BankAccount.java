
  public  abstract class BankAccount {
        private String accountNumber;
        private String accountHolderName;
        protected double balance;  // Protected to allow subclasses to access for custom logic (e.g., overdraft)

        public BankAccount(String accountNumber, String accountHolderName) {
            this.accountNumber = accountNumber;
            this.accountHolderName = accountHolderName;
            this.balance = 0.0;
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        public void setAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
        }

        public String getAccountHolderName() {
            return accountHolderName;
        }

        public void setAccountHolderName(String accountHolderName) {
            this.accountHolderName = accountHolderName;
        }

        public double getBalance() {
            return balance;
        }

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            } else {
                System.out.println("Deposit amount must be positive.");
            }
        }

        public void withdraw(double amount) {
            if (amount > 0 && balance >= amount) {
                balance -= amount;
            } else {
                System.out.println("Invalid withdrawal: insufficient funds or negative amount.");
            }
        }

        public abstract String getAccountDetails();
    }

