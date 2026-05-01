public class Main {
    public static void main(String[] args) {

        CheckingAccount c = new CheckingAccount("C001", 50000, 10000);
        SavingsAccount s = new SavingsAccount("S001", 80000, 4.5);
        COD cod = new COD("D001", 150000, 12);

        System.out.println("=== COMPTE COURANT ===");
        c.displayInfo();

        System.out.println("\n=== COMPTE EPARGNE ===");
        s.displayInfo();

        System.out.println("\n=== CERTIFICAT DEPOT ===");
        cod.displayInfo();
    }
}
