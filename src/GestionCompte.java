import java.util.ArrayList;

public class GestionCompte {

    private ArrayList<Compte> comptes = new ArrayList<>();

    public void ajouter(Compte c) {
        comptes.add(c);
    }

    public Compte chercherParNumero(String numero) {
        for (Compte c : comptes) {
            if (c.getNumeroTelephone().equals(numero)) return c;
        }
        return null;
    }

    public void afficherTous() {
        comptes.forEach(Compte::afficherInfos);
    }

    public void transferer(String sourceNum, String destNum, double montant) {
        Compte src = chercherParNumero(sourceNum);
        Compte dest = chercherParNumero(destNum);

        if (src == null || dest == null) {
            System.out.println("Numéro incorrect !");
            return;
        }

        if (src.debiter(montant)) {
            dest.crediter(montant);
            System.out.println("✔ Transfert réussi !");
        } else {
            System.out.println("❌ Solde insuffisant !");
        }
    }
}
