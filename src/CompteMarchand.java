public class CompteMarchand extends Compte {

    private String nomEntreprise;

    public CompteMarchand(int id, String numeroTelephone, double solde, String nomEntreprise) {
        super(id, numeroTelephone, solde);
        this.nomEntreprise = nomEntreprise;
    }

    @Override
    public void afficherInfos() {
        System.out.println("=== COMPTE MARCHAND ===");
        System.out.println("Entreprise : " + nomEntreprise);
        System.out.println("Numéro : " + numeroTelephone);
        System.out.printf("Solde : %.2f $\n", solde);
    }
}
