package ma.ensa;

// Les états ne connaissent pas le compte :
// ils reçoivent le solde et retournent le nouveau solde
public interface EtatCompte {
    double deposer(double solde, double montant);
    double retirer(double solde, double montant);
}
