package ma.ensa;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class EtatTransitionManager {
    private final List<Transition> transitions;

    private EtatTransitionManager(List<Transition> transitions) {
        this.transitions = List.copyOf(transitions);
    }

    // cherche la première transition possible depuis l'état actuel
    public Optional<EtatCompte> prochainEtat(Compte compte, EtatCompte actuel) {
        return transitions.stream()
                .filter(t -> t.source() == actuel.getClass())
                .filter(t -> t.condition().test(compte))
                .findFirst()
                .map(t -> creer(t.cible()));
    }

    private EtatCompte creer(Class<? extends EtatCompte> classe) {
        try {
            return classe.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Impossible de créer l'état", e);
        }
    }

    public static class Builder {
        private final List<Transition> transitions = new ArrayList<>();

        public Builder addTransition(Class<? extends EtatCompte> source,
                                     Class<? extends EtatCompte> cible,
                                     Predicate<Compte> condition) {
            transitions.add(new Transition(source, cible, condition));
            return this;
        }

        public EtatTransitionManager build() {
            return new EtatTransitionManager(transitions);
        }
    }
}
