package io.github.michelanaba24.candidaturesapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CandidatureController {

    @GetMapping("/candidatures")
    public List<Candidature> getCandidatures() {
       List<Candidature> candidatures = new ArrayList<>();
         candidatures.add(new Candidature(1, "Entreprise A", "Poste A", "Statut A"));
          candidatures.add(new Candidature(2, "Entreprise B", "Poste B", "Statut B"));
          candidatures.add(new Candidature(3, "Entreprise C", "Poste C", "Statut C"));

          return candidatures;
    }
}
