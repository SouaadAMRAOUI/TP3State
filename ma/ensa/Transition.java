package ma.ensa;

import java.util.function.Predicate;

// "si on est dans l'état source et que la condition est vraie, on va vers cible"
public record Transition(Class<? extends EtatCompte> source,
                         Class<? extends EtatCompte> cible,
                         Predicate<Compte> condition) {
}
