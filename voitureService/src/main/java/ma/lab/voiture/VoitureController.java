package ma.lab.voiture;


import java.util.List;
import java.util.Map;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class VoitureController {
    private final VoitureRepository repo;
    public VoitureController(VoitureRepository repo) { this.repo = repo; }

    @GetMapping("/")
    public Map<String,String> home() { return Map.of("service","service-voiture","status","running"); }

    @GetMapping({"/api/voitures", "/api/voitures/", "/api/cars", "/api/cars/", "/voitures", "/cars"})
    public List<Voiture> all() { return repo.findAll(); }

    private Voiture find(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Voiture introuvable"));
    }
    @GetMapping({"/api/voitures/{id}", "/api/cars/{id}", "/voitures/{id}", "/cars/{id}"})
    public Voiture one(@PathVariable Long id) { return find(id); }

    @GetMapping({"/api/voitures/byClient/{clientId}", "/api/cars/byClient/{clientId}"})
    public List<Voiture> byClient(@PathVariable Long clientId) { return repo.findByClientId(clientId); }

    @PostMapping({"/api/voitures", "/api/voitures/", "/api/cars", "/voitures", "/cars"})
    @ResponseStatus(HttpStatus.CREATED)
    public Voiture create(@Valid @RequestBody Voiture input) {
        input.setId(null); return repo.save(input);
    }
    @PutMapping({"/api/voitures/{id}", "/api/cars/{id}", "/voitures/{id}"})
    public Voiture update(@PathVariable Long id, @Valid @RequestBody Voiture input) {
        Voiture v = find(id);
        v.setMarque(input.getMarque()); v.setModele(input.getModele());
        v.setMatricule(input.getMatricule()); v.setClientId(input.getClientId());
        return repo.save(v);
    }
    @DeleteMapping({"/api/voitures/{id}", "/api/cars/{id}", "/voitures/{id}"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { repo.delete(find(id)); }
}
