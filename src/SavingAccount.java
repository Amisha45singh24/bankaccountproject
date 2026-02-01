
class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolderName, double interestRate) {
        super(accountNumber, accountHolderName);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        double interest = getBalance() * interestRate;
        deposit(interest);  // Reuses parent's deposit method for controlled balance update
    }

    @Override
    public String getAccountDetails() {
        return String.format("Savings Account #%s, Balance: $%.2f, Rate: %.1f%%", getAccountNumber(), getBalance(), interestRate * 100);
    }
}