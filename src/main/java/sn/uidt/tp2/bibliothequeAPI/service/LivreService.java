package sn.uidt.tp2.bibliothequeAPI.service;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import sn.uidt.tp2.bibliothequeAPI.model.Livre;

@Service
public class LivreService {

    private static final AtomicLong ID_SEQUENCE = new AtomicLong();

    private final Map<Long, Livre> livres = new ConcurrentHashMap<>();

    public List<Livre> findAll() {
        return livres.values()
                .stream()
                .sorted(Comparator.comparing(Livre::getId))
                .map(this::copyOf)
                .toList();
    }

    public Optional<Livre> findById(Long id) {
        return Optional.ofNullable(livres.get(id))
                .map(this::copyOf);
    }

    public Livre save(Livre livre) {
        Livre livreToPersist = copyOf(livre);

        if (livreToPersist.getId() == null) {
            livreToPersist.setId(ID_SEQUENCE.incrementAndGet());
        } else {
            ID_SEQUENCE.updateAndGet(currentValue -> Math.max(currentValue, livreToPersist.getId()));
        }

        livres.put(livreToPersist.getId(), copyOf(livreToPersist));
        return copyOf(livreToPersist);
    }

    public void deleteById(Long id) {
        livres.remove(id);
    }

    public List<Livre> search(String titre, String auteur) {
        String normalizedTitre = normalize(titre);
        String normalizedAuteur = normalize(auteur);

        return livres.values()
                .stream()
                .filter(livre -> matches(livre.getTitre(), normalizedTitre))
                .filter(livre -> matches(livre.getAuteur(), normalizedAuteur))
                .sorted(Comparator.comparing(Livre::getId))
                .map(this::copyOf)
                .toList();
    }

    private boolean matches(String source, String filter) {
        if (filter == null) {
            return true;
        }

        return source != null && source.toLowerCase(Locale.ROOT).contains(filter);
    }

    private String normalize(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim().toLowerCase(Locale.ROOT);
    }

    private Livre copyOf(Livre source) {
        return new Livre(
                source.getId(),
                source.getTitre(),
                source.getAuteur(),
                source.getIsbn(),
                source.getAnneePublication(),
                source.isDisponible()
        );
    }
}
