package fr.mathieu.rezo.back.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "offres_et_demandes")
public class Savoir {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "savoir_id", nullable = false)
    private Long id;

    @Column(name = "nom_savoir", nullable = false)
    private String nom;

    @Enumerated(EnumType.STRING)
    @Column(name = "role_savoir", nullable = false)
    private ERole role;

    @ManyToMany(mappedBy = "savoirs")
    private List<Permanence> permanences;

    public Savoir() {
    }

    public Savoir(String nom, ERole role) {
        this.nom = nom;
        this.role = role;
    }

    @JsonIgnore
    public List<Permanence> getPermanences() {
        return this.permanences;
    }

}
