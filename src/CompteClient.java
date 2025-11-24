public class CompteClient extends Compte {

    private String nom;

    public CompteClient(int id, String numeroTelephone, double solde, String nom) {
        super(id, numeroTelephone, solde);
        this.nom = nom;
    }

    @Override
    public void afficherInfos() {
        System.out.println("=== COMPTE CLIENT ===");
        System.out.println("Nom : " + nom);
        System.out.println("Numéro : " + numeroTelephone);
        System.out.printf("Solde : %.2f $\n", solde);
    }
}
