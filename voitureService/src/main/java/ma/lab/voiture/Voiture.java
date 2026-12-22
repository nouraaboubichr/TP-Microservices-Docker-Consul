package ma.lab.voiture;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Voiture {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String marque;
    @NotBlank private String modele;
    @NotBlank private String matricule;
    @NotNull @Positive private Long clientId;

    public Voiture() {}
    public Voiture(String marque, String modele, String matricule, Long clientId) {
        this.marque = marque; this.modele = modele; this.matricule = matricule; this.clientId = clientId;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }
    public String getModele() { return modele; }
    public void setModele(String modele) { this.modele = modele; }
    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }
    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }
}
