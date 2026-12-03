package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tn.esprit.backend.dto.EntrepriseDto;
import tn.esprit.backend.dto.EquipeDto;
import tn.esprit.backend.dto.ProjetDto;
import tn.esprit.backend.dto.ProjetDetailleDto;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IEntrepriseService;
import tn.esprit.backend.service.IEquipeService;
import tn.esprit.backend.service.IProjetService;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ControllerDtoMappingTests {

    @Test
    void addEntrepriseMapsRequestAndResponse() {
        IEntrepriseService service = mock(IEntrepriseService.class);
        Entreprise saved = entreprise(10L, "Acme", "Paris");
        when(service.addEntreprise(any(Entreprise.class))).thenReturn(saved);

        EntrepriseDto response = new EntrepriseController(service)
                .addEntreprise(new EntrepriseDto(null, "Acme", "Paris"));

        ArgumentCaptor<Entreprise> captor = ArgumentCaptor.forClass(Entreprise.class);
        verify(service).addEntreprise(captor.capture());
        assertNull(captor.getValue().getId());
        assertEquals("Acme", captor.getValue().getNom());
        assertEquals("Paris", captor.getValue().getAdresse());
        assertEquals(new EntrepriseDto(10L, "Acme", "Paris"), response);
    }

    @Test
    void updateEntrepriseMapsRequestAndResponse() {
        IEntrepriseService service = mock(IEntrepriseService.class);
        Entreprise saved = entreprise(10L, "Acme", "Paris");
        when(service.updateEntreprise(any(Entreprise.class))).thenReturn(saved);

        EntrepriseDto response = new EntrepriseController(service)
                .updateEntreprise(new EntrepriseDto(10L, "Acme", "Paris"));

        ArgumentCaptor<Entreprise> captor = ArgumentCaptor.forClass(Entreprise.class);
        verify(service).updateEntreprise(captor.capture());
        assertEquals(10L, captor.getValue().getId());
        assertEquals("Acme", captor.getValue().getNom());
        assertEquals("Paris", captor.getValue().getAdresse());
        assertEquals(new EntrepriseDto(10L, "Acme", "Paris"), response);
    }

    @Test
    void addEquipeMapsNestedEntreprise() {
        IEquipeService service = mock(IEquipeService.class);
        Equipe saved = equipe(20L, "Platform", "Cloud", entreprise(5L, "Acme", "Paris"));
        when(service.addEquipe(any(Equipe.class))).thenReturn(saved);

        EquipeDto response = new EquipeController(service).addEquipe(
                new EquipeDto(null, "Platform", "Cloud", new EntrepriseDto(5L, "Acme", "Paris")));

        ArgumentCaptor<Equipe> captor = ArgumentCaptor.forClass(Equipe.class);
        verify(service).addEquipe(captor.capture());
        assertNull(captor.getValue().getId());
        assertEquals("Platform", captor.getValue().getNom());
        assertEquals("Cloud", captor.getValue().getSpecialite());
        assertEquals(5L, captor.getValue().getEntreprise().getId());
        assertEquals(new EntrepriseDto(5L, "Acme", "Paris"), response.entreprise());
    }

    @Test
    void updateEquipeMapsRequestWithoutEntreprise() {
        IEquipeService service = mock(IEquipeService.class);
        Equipe saved = equipe(20L, "Platform", "Cloud", null);
        when(service.updateEquipe(any(Equipe.class))).thenReturn(saved);

        EquipeDto response = new EquipeController(service)
                .updateEquipe(new EquipeDto(20L, "Platform", "Cloud", null));

        ArgumentCaptor<Equipe> captor = ArgumentCaptor.forClass(Equipe.class);
        verify(service).updateEquipe(captor.capture());
        assertEquals(20L, captor.getValue().getId());
        assertNull(captor.getValue().getEntreprise());
        assertNull(response.entreprise());
    }

    @Test
    void addProjetMapsRequestAndResponse() {
        IProjetService service = mock(IProjetService.class);
        Projet saved = projet(30L, "Migration");
        when(service.addProjet(any(Projet.class))).thenReturn(saved);

        ProjetDto response = new ProjetController(service).addProjet(new ProjetDto(null, "Migration"));

        ArgumentCaptor<Projet> captor = ArgumentCaptor.forClass(Projet.class);
        verify(service).addProjet(captor.capture());
        assertNull(captor.getValue().getId());
        assertEquals("Migration", captor.getValue().getSujet());
        assertEquals(new ProjetDto(30L, "Migration"), response);
    }

    @Test
    void updateProjetMapsRequestAndResponse() {
        IProjetService service = mock(IProjetService.class);
        Projet saved = projet(30L, "Migration");
        when(service.updateProjet(any(Projet.class))).thenReturn(saved);

        ProjetDto response = new ProjetController(service).updateProjet(new ProjetDto(30L, "Migration"));

        ArgumentCaptor<Projet> captor = ArgumentCaptor.forClass(Projet.class);
        verify(service).updateProjet(captor.capture());
        assertEquals(30L, captor.getValue().getId());
        assertEquals("Migration", captor.getValue().getSujet());
        assertEquals(new ProjetDto(30L, "Migration"), response);
    }

    @Test
    void addProjetDetailleMapsRequestAndResponse() {
        IProjetDetailleService service = mock(IProjetDetailleService.class);
        LocalDate dateDebut = LocalDate.of(2026, 12, 3);
        ProjetDetaille saved = projetDetaille(40L, "API", "Java", 1250.0, dateDebut);
        when(service.addProjetDetaille(any(ProjetDetaille.class))).thenReturn(saved);

        ProjetDetailleDto response = new ProjetDetailleController(service).addProjetDetaille(
                new ProjetDetailleDto(null, "API", "Java", 1250.0, dateDebut));

        ArgumentCaptor<ProjetDetaille> captor = ArgumentCaptor.forClass(ProjetDetaille.class);
        verify(service).addProjetDetaille(captor.capture());
        assertNull(captor.getValue().getId());
        assertEquals("API", captor.getValue().getDescription());
        assertEquals("Java", captor.getValue().getTechnologie());
        assertEquals(1250.0, captor.getValue().getCoutProvisoire());
        assertEquals(dateDebut, captor.getValue().getDateDebut());
        assertEquals(new ProjetDetailleDto(40L, "API", "Java", 1250.0, dateDebut), response);
    }

    @Test
    void updateProjetDetailleMapsRequestAndResponse() {
        IProjetDetailleService service = mock(IProjetDetailleService.class);
        LocalDate dateDebut = LocalDate.of(2026, 12, 3);
        ProjetDetaille saved = projetDetaille(40L, "API", "Java", 1250.0, dateDebut);
        when(service.updateProjetDetaille(any(ProjetDetaille.class))).thenReturn(saved);

        ProjetDetailleDto response = new ProjetDetailleController(service).updateProjetDetaille(
                new ProjetDetailleDto(40L, "API", "Java", 1250.0, dateDebut));

        ArgumentCaptor<ProjetDetaille> captor = ArgumentCaptor.forClass(ProjetDetaille.class);
        verify(service).updateProjetDetaille(captor.capture());
        assertEquals(40L, captor.getValue().getId());
        assertEquals("API", captor.getValue().getDescription());
        assertEquals("Java", captor.getValue().getTechnologie());
        assertEquals(1250.0, captor.getValue().getCoutProvisoire());
        assertEquals(dateDebut, captor.getValue().getDateDebut());
        assertEquals(new ProjetDetailleDto(40L, "API", "Java", 1250.0, dateDebut), response);
    }

    private static Entreprise entreprise(Long id, String nom, String adresse) {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(id);
        entreprise.setNom(nom);
        entreprise.setAdresse(adresse);
        return entreprise;
    }

    private static Equipe equipe(Long id, String nom, String specialite, Entreprise entreprise) {
        Equipe equipe = new Equipe();
        equipe.setId(id);
        equipe.setNom(nom);
        equipe.setSpecialite(specialite);
        equipe.setEntreprise(entreprise);
        return equipe;
    }

    private static Projet projet(Long id, String sujet) {
        Projet projet = new Projet();
        projet.setId(id);
        projet.setSujet(sujet);
        return projet;
    }

    private static ProjetDetaille projetDetaille(
            Long id,
            String description,
            String technologie,
            Double coutProvisoire,
            LocalDate dateDebut) {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        projetDetaille.setId(id);
        projetDetaille.setDescription(description);
        projetDetaille.setTechnologie(technologie);
        projetDetaille.setCoutProvisoire(coutProvisoire);
        projetDetaille.setDateDebut(dateDebut);
        return projetDetaille;
    }
}
