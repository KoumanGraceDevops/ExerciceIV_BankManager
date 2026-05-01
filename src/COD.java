public class COD extends BankAccount {

    private int duration;

    public COD(String account, double balance, int duration) {
        super(account, balance);
        this.duration = duration;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Durée : " + duration + " mois");
    }
}
