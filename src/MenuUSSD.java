import java.util.Scanner;

public class MenuUSSD {

    private GestionCompte gestion = new GestionCompte();
    private Scanner sc = new Scanner(System.in);

    public MenuUSSD() {
        // exemple de compte client
        gestion.ajouter(new CompteClient(1, "0990000001", 50, "Patrick"));
    }

    public void demarrer() {
        while (true) {
            System.out.println("\n=== *111# MPESA ===");
            System.out.println("1. Transfert d'argent");
            System.out.println("2. Retrait chez agent");
            System.out.println("3. Paiement marchand");
            System.out.println("4. Voir mon solde");
            System.out.println("5. Quitter");
            System.out.print("Choisissez : ");

            int choix = sc.nextInt();
            switch (choix) {
                case 1 -> transfert();
                case 2 -> retrait();
                case 3 -> paiement();
                case 4 -> voirSolde();
                case 5 -> { System.out.println("Merci !"); return; }
                default -> System.out.println("Option invalide.");
            }
        }
    }

    private void transfert() {
        System.out.print("Votre numéro : ");
        String src = sc.next();
        System.out.print("Numéro bénéficiaire : ");
        String dst = sc.next();
        System.out.print("Montant ($) : ");
        double montant = sc.nextDouble();
        gestion.transferer(src, dst, montant);
    }

    private void retrait() {
        System.out.print("Votre numéro : ");
        String num = sc.next();
        System.out.print("Montant ($) : ");
        double montant = sc.nextDouble();
        Compte c = gestion.chercherParNumero(num);
        if (c == null) System.out.println("Compte introuvable !");
        else if (c.debiter(montant)) System.out.println("✔ Retrait effectué !");
        else System.out.println("❌ Solde insuffisant !");
    }

    private void paiement() {
        System.out.print("Votre numéro : ");
        String num = sc.next();
        System.out.print("Montant ($) : ");
        double montant = sc.nextDouble();
        Compte c = gestion.chercherParNumero(num);
        if (c == null) System.out.println("Compte introuvable !");
        else if (c.debiter(montant)) System.out.println("✔ Paiement effectué !");
        else System.out.println("❌ Solde insuffisant !");
    }

    private void voirSolde() {
        System.out.print("Votre numéro : ");
        String num = sc.next();
        Compte c = gestion.chercherParNumero(num);
        if (c == null) System.out.println("Compte introuvable !");
        else System.out.printf("Solde actuel : %.2f $\n", c.getSolde());
    }
}
