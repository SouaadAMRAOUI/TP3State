package ma.ensa;

public class CompteDecouvert implements EtatCompte {
    public double deposer(double solde, double montant) { return solde + montant; }
    public double retirer(double solde, double montant) { return solde - montant; }
}
