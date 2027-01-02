package io.github.michelanaba24.candidaturesapi;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Candidature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String entreprise;
    private String poste;
    private String statut;
    private Integer utilisateurId;

    protected Candidature() {}   // exigé par JPA

    public Candidature(String entreprise, String poste, String statut, Integer utilisateurId) {
        this.entreprise = entreprise;
        this.poste = poste;
        this.statut = statut;
        this.utilisateurId = utilisateurId;
    }

    public Integer getId() { return id; }
    public String getEntreprise() { return entreprise; }
    public String getPoste() { return poste; }
    public String getStatut() { return statut; }
    public Integer getUtilisateurId() { return utilisateurId; }
}