package io.github.michelanaba24.candidaturesapi;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CandidatureController {

    private final CandidatureRepository candidatureRepository;
    private final Integer utilisateurId = 1; // Remplacez par l'ID de l'utilisateur connecté

    public CandidatureController(CandidatureRepository candidatureRepository) {
        this.candidatureRepository = candidatureRepository;
    }


    @GetMapping("/candidatures")
    public List<Candidature> getCandidatures() {
        return candidatureRepository.findAll();
    }

    @PostMapping("/candidatures")
    @ResponseStatus(HttpStatus.CREATED)
    public Candidature createCandidature(@RequestBody AddCandidatureRequest candidatureRequest) {
        Candidature candidature = new Candidature(candidatureRequest.entreprise(), candidatureRequest.poste(), candidatureRequest.statut(), utilisateurId);
        return candidatureRepository.save(candidature);
    }

    @GetMapping("/candidatures/{id}")
    public Candidature getCandidatureById(@PathVariable int id) {
        return candidatureRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Candidature not found"));
    }

}
