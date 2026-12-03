package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.dto.ProjetDto;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "false")
public class ProjetController {

    IProjetService projetService;

    @PostMapping("/add")
    public ProjetDto addProjet(@RequestBody ProjetDto projetDto) {
        return toDto(projetService.addProjet(toEntity(projetDto)));
    }

    @PutMapping("/update")
    public ProjetDto updateProjet(@RequestBody ProjetDto projetDto) {
        return toDto(projetService.updateProjet(toEntity(projetDto)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public Projet getProjetById(@PathVariable Long id) {
        return projetService.getProjetById(id);
    }

    @GetMapping("/all")
    public List<Projet> getAllProjets() {
        return projetService.getAllProjets();
    }

    private Projet toEntity(ProjetDto projetDto) {
        Projet projet = new Projet();
        projet.setId(projetDto.id());
        projet.setSujet(projetDto.sujet());
        return projet;
    }

    private ProjetDto toDto(Projet projet) {
        return new ProjetDto(projet.getId(), projet.getSujet());
    }
}
