package io.github.michelanaba24.candidaturesapi;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CandidatureController {

    public CandidatureController() {
        candidatures.add(new Candidature(1, "Entreprise A", "Poste A", "Statut A"));
        candidatures.add(new Candidature(2, "Entreprise B", "Poste B", "Statut B"));
        candidatures.add(new Candidature(3, "Entreprise C", "Poste C", "Statut C"));

    }

    private final List<Candidature> candidatures = new ArrayList<>();


    @GetMapping("/candidatures")
    public List<Candidature> getCandidatures() {
        return candidatures;
    }

    @PostMapping("/candidatures")
    @ResponseStatus(HttpStatus.CREATED)
    public Candidature createCandidature(@RequestBody AddCandidatureRequest candidatureRequest) {
        int newId = candidatures.size() + 1;
        Candidature candidature = new Candidature(newId, candidatureRequest.entreprise(), candidatureRequest.poste(), candidatureRequest.statut());
        candidatures.add(candidature);
        return candidature;
    }

    @GetMapping("/candidatures/{id}")
    public Candidature getCandidatureById(@PathVariable int id) {
        return candidatures.stream()
                .filter(candidature -> candidature.id() == id)
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Candidature not found"));
    }

}
