package javaweb.hackaton.service;

import javaweb.hackaton.model.Attraction;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AttractionService {
    private List<Attraction> attractions = new ArrayList<>();
    private Long nextId = 1L;

    public AttractionService() {

        save(new Attraction(null, "Vinh Ha Long", "Quang Ninh", "dep", 5.0, "halong"));
        save(new Attraction(null, "Pho Co Hoi An", "Quang Nam", "dep", 4.5, "hoian"));
        save(new Attraction(null, "Co Do Hue", "Thua Thien Hue", "dep", 4.8, "hue"));
    }

    public List<Attraction> getAllAttractions() {
        return new ArrayList<>(attractions);
    }

    public List<Attraction> searchAttractions(String query) {
        if (query == null || query.isEmpty()) {
            return getAllAttractions();
        }
        return attractions.stream()
                .filter(a -> a.getName().toLowerCase().contains(query.toLowerCase()) ||
                             a.getLocation().toLowerCase().contains(query.toLowerCase()))
                .toList();
    }

    public Optional<Attraction> findById(Long id) {
        return attractions.stream().filter(a -> a.getId().equals(id)).findFirst();
    }

    public Attraction save(Attraction attraction) {
        if (attraction.getId() == null) {
            attraction.setId(nextId++);
        } else {
            attractions.removeIf(a -> a.getId().equals(attraction.getId()));
        }
        attractions.add(attraction);
        return attraction;
    }

    public boolean deleteById(Long id) {
        return attractions.removeIf(a -> a.getId().equals(id));
    }
}
