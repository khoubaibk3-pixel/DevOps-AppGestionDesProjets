package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.dto.ProjetDetailleDto;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "false")
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ProjetDetailleDto addProjetDetaille(@RequestBody ProjetDetailleDto projetDetailleDto) {
        return toDto(projetDetailleService.addProjetDetaille(toEntity(projetDetailleDto)));
    }

    @PutMapping("/update")
    public ProjetDetailleDto updateProjetDetaille(@RequestBody ProjetDetailleDto projetDetailleDto) {
        return toDto(projetDetailleService.updateProjetDetaille(toEntity(projetDetailleDto)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetaille getProjetDetailleById(@PathVariable Long id) {
        return projetDetailleService.getProjetDetailleById(id);
    }

    @GetMapping("/all")
    public List<ProjetDetaille> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetaille> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId);
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetaille assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId);
    }

    private ProjetDetaille toEntity(ProjetDetailleDto projetDetailleDto) {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        projetDetaille.setId(projetDetailleDto.id());
        projetDetaille.setDescription(projetDetailleDto.description());
        projetDetaille.setTechnologie(projetDetailleDto.technologie());
        projetDetaille.setCoutProvisoire(projetDetailleDto.coutProvisoire());
        projetDetaille.setDateDebut(projetDetailleDto.dateDebut());
        return projetDetaille;
    }

    private ProjetDetailleDto toDto(ProjetDetaille projetDetaille) {
        return new ProjetDetailleDto(
                projetDetaille.getId(),
                projetDetaille.getDescription(),
                projetDetaille.getTechnologie(),
                projetDetaille.getCoutProvisoire(),
                projetDetaille.getDateDebut());
    }
}
