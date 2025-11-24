public class CompteAdministrateur extends Compte {

    private String niveauAcces;

    public CompteAdministrateur(int id, String numeroTelephone, double solde, String niveauAcces) {
        super(id, numeroTelephone, solde);
        this.niveauAcces = niveauAcces;
    }

    @Override
    public void afficherInfos() {
        System.out.println("=== COMPTE ADMIN ===");
        System.out.println("Niveau d'accès : " + niveauAcces);
        System.out.println("Numéro : " + numeroTelephone);
        System.out.printf("Solde : %.2f $\n", solde);
    }
}
