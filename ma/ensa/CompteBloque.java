package ma.ensa;

public class CompteBloque implements EtatCompte {
    public double deposer(double solde, double montant) { return solde + montant; }

    // compte bloqué : le retrait ne change rien
    public double retirer(double solde, double montant) {
        System.out.println("Retrait refusé : compte bloqué");
        return solde;
    }
}
