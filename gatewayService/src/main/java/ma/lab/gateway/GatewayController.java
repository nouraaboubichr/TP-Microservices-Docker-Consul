package ma.lab.gateway;


import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GatewayController {
    @GetMapping("/")
    public Map<String,String> home() {
        return Map.of("service","gateway","clients","/api/clients","voitures","/api/voitures");
    }
}
