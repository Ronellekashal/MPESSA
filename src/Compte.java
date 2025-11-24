public abstract class Compte {

    protected int id;
    protected String numeroTelephone;
    protected double solde;

    public Compte(int id, String numeroTelephone, double solde) {
        this.id = id;
        this.numeroTelephone = numeroTelephone;
        this.solde = solde;
    }

    public void crediter(double montant) {
        solde += montant;
    }

    public boolean debiter(double montant) {
        if (montant <= solde) {
            solde -= montant;
            return true;
        }
        return false;
    }

    public abstract void afficherInfos();

    public int getId() { return id; }
    public String getNumeroTelephone() { return numeroTelephone; }
    public double getSolde() { return solde; }
}
