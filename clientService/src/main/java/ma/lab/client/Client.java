package ma.lab.client;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Client {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String nom;
    @Min(0) private Integer age;

    public Client() {}
    public Client(String nom, Integer age) { this.nom = nom; this.age = age; }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}
