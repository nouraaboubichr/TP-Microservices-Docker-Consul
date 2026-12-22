package ma.lab.voiture;


import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SeedVoitures implements CommandLineRunner {
    private final VoitureRepository repo;
    public SeedVoitures(VoitureRepository repo) { this.repo = repo; }
    @Override
    public void run(String... args) {
        if (repo.count() == 0) {
            repo.save(new Voiture("Toyota", "Yaris", "12345-A-1", 1L));
            repo.save(new Voiture("Renault", "Clio", "67890-B-2", 2L));
        }
    }
}
