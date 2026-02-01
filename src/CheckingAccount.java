class CheckingAccount extends BankAccount {
        private double overdraftLimit;

        public CheckingAccount(String accountNumber, String accountHolderName, double overdraftLimit) {
            super(accountNumber, accountHolderName);
            this.overdraftLimit = overdraftLimit;
        }

        @Override
        public void withdraw(double amount) {
            if (amount > 0) {
                if (balance - amount >= -overdraftLimit) {
                    balance -= amount;  // Direct access to protected balance for custom logic
                    if (balance < 0) {
                        System.out.println("Overdraft used. Current balance: $" + balance);
                    }
                } else {
                    System.out.println("Withdrawal denied: exceeds overdraft limit.");
                }
            } else {
                System.out.println("Withdrawal amount must be positive.");
            }
        }

        @Override
        public String getAccountDetails() {
            return String.format("Checking Account #%s, Balance: $%.2f, Limit: $%.2f", getAccountNumber(), getBalance(), overdraftLimit);
        }
    }
