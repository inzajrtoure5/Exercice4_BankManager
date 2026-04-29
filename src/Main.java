public class Main {

    public static void main(String[] args) {

        // Créer une instance de CheckingAccount
        CheckingAccount checkingAccount = new CheckingAccount();
        checkingAccount.account = "Compte Courant A";
        checkingAccount.balance = 15000.00;
        checkingAccount.limit = 5000.00;
        System.out.println("Compte : " + checkingAccount.account);
        System.out.println("Solde : " + checkingAccount.balance);
        System.out.println("Limite : " + checkingAccount.limit);

        // Créer une instance de SavingsAccount
        SavingsAccount savingsAccount = new SavingsAccount();
        savingsAccount.account = "Compte Epargne B";
        savingsAccount.balance = 50000.00;
        savingsAccount.interestRate = 3.5;
        System.out.println("Compte : " + savingsAccount.account);
        System.out.println("Solde : " + savingsAccount.balance);
        System.out.println("Taux : " + savingsAccount.interestRate);

        // Créer une instance de COD
        COD cod = new COD();
        cod.account = "Certificat de Depot C";
        cod.balance = 50000.00;
        cod.duration = 12;
        System.out.println("Compte : " + cod.account);
        System.out.println("Solde : " + cod.balance);
        System.out.println("Duree : " + cod.duration + " mois");
    }
}