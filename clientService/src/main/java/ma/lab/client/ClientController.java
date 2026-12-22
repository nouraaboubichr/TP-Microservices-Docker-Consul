package ma.lab.client;


import java.util.List;
import java.util.Map;
import jakarta.validation.Valid;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ClientController {
    private final ClientRepository repo;
    private final RestTemplate http;
    public ClientController(ClientRepository repo, RestTemplate http) {
        this.repo = repo; this.http = http;
    }

    @GetMapping("/")
    public Map<String,String> home() { return Map.of("service","service-client","status","running"); }

    @GetMapping({"/api/clients", "/api/clients/", "/clients", "/clients/"})
    public List<Client> all() { return repo.findAll(); }

    private Client find(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable"));
    }
    @GetMapping({"/api/clients/{id}", "/clients/{id}"})
    public Client one(@PathVariable Long id) { return find(id); }

    @PostMapping({"/api/clients", "/api/clients/", "/clients", "/clients/"})
    @ResponseStatus(HttpStatus.CREATED)
    public Client create(@Valid @RequestBody Client client) {
        client.setId(null); return repo.save(client);
    }
    @PutMapping({"/api/clients/{id}", "/clients/{id}"})
    public Client update(@PathVariable Long id, @Valid @RequestBody Client input) {
        Client client = find(id);
        client.setNom(input.getNom()); client.setAge(input.getAge()); return repo.save(client);
    }
    @DeleteMapping({"/api/clients/{id}", "/clients/{id}"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { repo.delete(find(id)); }

    @GetMapping({"/api/clients/{id}/voitures", "/clients/{id}/voitures", "/api/clients/{id}/cars"})
    public List<VoitureDTO> voitures(@PathVariable Long id) {
        find(id);
        try {
            return http.exchange("http://service-voiture/api/voitures/byClient/{id}",
                    HttpMethod.GET, null, new ParameterizedTypeReference<List<VoitureDTO>>() {}, id).getBody();
        } catch (RestClientException | IllegalStateException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Service Voiture indisponible");
        }
    }
}
