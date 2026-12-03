package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.dto.EntrepriseDto;
import tn.esprit.backend.dto.EquipeDto;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "false")
public class EquipeController {

    IEquipeService equipeService;

    @PostMapping("/add")
    public EquipeDto addEquipe(@RequestBody EquipeDto equipeDto) {
        return toDto(equipeService.addEquipe(toEntity(equipeDto)));
    }

    @PutMapping("/update")
    public EquipeDto updateEquipe(@RequestBody EquipeDto equipeDto) {
        return toDto(equipeService.updateEquipe(toEntity(equipeDto)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public Equipe getEquipeById(@PathVariable Long id) {
        return equipeService.getEquipeById(id);
    }

    @GetMapping("/all")
    public List<Equipe> getAllEquipes() {
        return equipeService.getAllEquipes();
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<Equipe> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return equipeService.getEquipesByEntreprise(entrepriseId);
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public Equipe assignEquipeToEntreprise(@PathVariable Long equipeId, @PathVariable Long entrepriseId) {
        return equipeService.assignEquipeToEntreprise(equipeId, entrepriseId);
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public Equipe assignEquipeToProjet(@PathVariable Long equipeId, @PathVariable Long projetId) {
        return equipeService.assignEquipeToProjet(equipeId, projetId);
    }

    private Equipe toEntity(EquipeDto equipeDto) {
        Equipe equipe = new Equipe();
        equipe.setId(equipeDto.id());
        equipe.setNom(equipeDto.nom());
        equipe.setSpecialite(equipeDto.specialite());

        if (equipeDto.entreprise() != null) {
            Entreprise entreprise = new Entreprise();
            entreprise.setId(equipeDto.entreprise().id());
            entreprise.setNom(equipeDto.entreprise().nom());
            entreprise.setAdresse(equipeDto.entreprise().adresse());
            equipe.setEntreprise(entreprise);
        }

        return equipe;
    }

    private EquipeDto toDto(Equipe equipe) {
        EntrepriseDto entrepriseDto = equipe.getEntreprise() == null
                ? null
                : new EntrepriseDto(
                        equipe.getEntreprise().getId(),
                        equipe.getEntreprise().getNom(),
                        equipe.getEntreprise().getAdresse());
        return new EquipeDto(equipe.getId(), equipe.getNom(), equipe.getSpecialite(), entrepriseDto);
    }
}
