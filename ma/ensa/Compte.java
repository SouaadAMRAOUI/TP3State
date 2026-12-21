package ma.ensa;

import java.util.Optional;

public class Compte {
    private double solde = 0;
    private EtatCompte etat = new CompteNormal(); // état de départ
    private final EtatTransitionManager manager;

    public Compte(EtatTransitionManager manager) {
        this.manager = manager;
    }

    public void deposer(double montant) {
        solde = etat.deposer(solde, montant);
        changerEtat();
    }

    public void retirer(double montant) {
        solde = etat.retirer(solde, montant);
        changerEtat();
    }

    // on répète car on peut passer de Normal à Decouvert puis à Bloque
    // (attention : les transitions ne doivent pas former une boucle)
    private void changerEtat() {
        Optional<EtatCompte> suivant = manager.prochainEtat(this, etat);
        while (suivant.isPresent()) {
            etat = suivant.get();
            suivant = manager.prochainEtat(this, etat);
        }
    }

    public double getSolde() { return solde; }
    public String getEtatName() { return etat.getClass().getSimpleName(); }
}
