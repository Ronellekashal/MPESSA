public class Transaction {

    private int idTransaction;
    private int idCompte;
    private double montant;
    private String type;
    private String date;

    public Transaction(int idTransaction, int idCompte, double montant, String type, String date) {
        this.idTransaction = idTransaction;
        this.idCompte = idCompte;
        this.montant = montant;
        this.type = type;
        this.date = date;
    }

    public void afficher() {
        System.out.println(idTransaction + " | " + type + " | " + montant + " FC | " + date);
    }
}
