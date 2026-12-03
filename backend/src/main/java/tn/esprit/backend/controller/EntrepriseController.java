package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.dto.EntrepriseDto;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "false")
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public EntrepriseDto addEntreprise(@RequestBody EntrepriseDto entrepriseDto) {
        return toDto(entrepriseService.addEntreprise(toEntity(entrepriseDto)));
    }

    @PutMapping("/update")
    public EntrepriseDto updateEntreprise(@RequestBody EntrepriseDto entrepriseDto) {
        return toDto(entrepriseService.updateEntreprise(toEntity(entrepriseDto)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public Entreprise getEntrepriseById(@PathVariable Long id) {
        return entrepriseService.getEntrepriseById(id);
    }

    @GetMapping("/all")
    public List<Entreprise> getAllEntreprises() {
        return entrepriseService.getAllEntreprises();
    }

    private Entreprise toEntity(EntrepriseDto entrepriseDto) {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(entrepriseDto.id());
        entreprise.setNom(entrepriseDto.nom());
        entreprise.setAdresse(entrepriseDto.adresse());
        return entreprise;
    }

    private EntrepriseDto toDto(Entreprise entreprise) {
        return new EntrepriseDto(entreprise.getId(), entreprise.getNom(), entreprise.getAdresse());
    }
}
