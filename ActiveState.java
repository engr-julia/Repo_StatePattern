public class ActiveState implements AccountState {

    @Override
    public void deposit(Account account, Double amount) {
        account.addBalance(amount);
        System.out.println(account.toString());
    }

    @Override
    public void withdraw(Account account, Double amount) {
        if (amount <= account.getBalance()) {
            account.deductBalance(amount);
            System.out.println(account.toString());
        } else {
            System.out.println("Insufficient balance!");
            System.out.println(account.toString());
        }
    }

    @Override
    public void activate(Account account) {
        System.out.println("Account is already activated!");
    }

    @Override
    public void suspend(Account account) {
        account.setAccountState(new SuspendedState());
        System.out.println("Account is suspended!");
    }

    @Override
    public void close(Account account) {
        account.setAccountState(new ClosedState());
        System.out.println("Account is closed!");
    }
}
