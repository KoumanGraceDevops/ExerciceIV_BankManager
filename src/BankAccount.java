public class BankAccount {

    protected String account;
    protected double balance;

    public BankAccount(String account, double balance) {
        this.account = account;
        this.balance = balance;
    }

    public void displayInfo() {
        System.out.println("Compte : " + account);
        System.out.println("Solde : " + balance);
    }
}
