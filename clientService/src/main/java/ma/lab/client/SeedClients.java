package ma.lab.client;


import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SeedClients implements CommandLineRunner {
    private final ClientRepository repo;
    public SeedClients(ClientRepository repo) { this.repo = repo; }
    @Override
    public void run(String... args) {
        if (repo.count() == 0) {
            repo.save(new Client("Salma", 22));
            repo.save(new Client("Youssef", 25));
        }
    }
}
