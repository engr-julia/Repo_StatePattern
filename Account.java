public class Account {

    private String accountNumber;
    private Double balance;
    private AccountState accountState;

    public Account(String accountNumber, Double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountState = new ActiveState(); // default state
    }

    // State transition
    public void setAccountState(AccountState accountState) {
        this.accountState = accountState;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public Double getBalance() {
        return balance;
    }

    // Balance modifiers
    public void addBalance(Double amount) {
        balance += amount;
    }

    public void deductBalance(Double amount) {
        balance -= amount;
    }

    // Delegate behavior to current state
    public void deposit(Double amount) {
        accountState.deposit(this, amount);
    }

    public void withdraw(Double amount) {
        accountState.withdraw(this, amount);
    }

    public void activate() {
        accountState.activate(this);
    }

    public void suspend() {
        accountState.suspend(this);
    }

    public void close() {
        accountState.close(this);
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber + " | Balance: " + balance;
    }
}
