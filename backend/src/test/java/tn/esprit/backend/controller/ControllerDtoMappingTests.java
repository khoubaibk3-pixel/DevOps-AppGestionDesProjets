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
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ControllerDtoMappingTests {

    @Test
    void entrepriseControllerDelegatesReadAndDeleteEndpoints() {
        IEntrepriseService service = mock(IEntrepriseService.class);
        Entreprise entreprise = entreprise(10L, "Acme", "Paris");
        List<Entreprise> entreprises = List.of(entreprise);
        when(service.getEntrepriseById(10L)).thenReturn(entreprise);
        when(service.getAllEntreprises()).thenReturn(entreprises);
        EntrepriseController controller = new EntrepriseController(service);

        assertSame(entreprise, controller.getEntrepriseById(10L));
        assertSame(entreprises, controller.getAllEntreprises());
        controller.deleteEntreprise(10L);

        verify(service).deleteEntreprise(10L);
    }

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
    void equipeControllerDelegatesReadAssignmentAndDeleteEndpoints() {
        IEquipeService service = mock(IEquipeService.class);
        Equipe equipe = equipe(20L, "Platform", "Cloud", null);
        List<Equipe> equipes = List.of(equipe);
        when(service.getEquipeById(20L)).thenReturn(equipe);
        when(service.getAllEquipes()).thenReturn(equipes);
        when(service.getEquipesByEntreprise(10L)).thenReturn(equipes);
        when(service.assignEquipeToEntreprise(20L, 10L)).thenReturn(equipe);
        when(service.assignEquipeToProjet(20L, 30L)).thenReturn(equipe);
        EquipeController controller = new EquipeController(service);

        assertSame(equipe, controller.getEquipeById(20L));
        assertSame(equipes, controller.getAllEquipes());
        assertSame(equipes, controller.getEquipesByEntreprise(10L));
        assertSame(equipe, controller.assignEquipeToEntreprise(20L, 10L));
        assertSame(equipe, controller.assignEquipeToProjet(20L, 30L));
        controller.deleteEquipe(20L);

        verify(service).deleteEquipe(20L);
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
    void projetControllerDelegatesReadAndDeleteEndpoints() {
        IProjetService service = mock(IProjetService.class);
        Projet projet = projet(30L, "Migration");
        List<Projet> projets = List.of(projet);
        when(service.getProjetById(30L)).thenReturn(projet);
        when(service.getAllProjets()).thenReturn(projets);
        ProjetController controller = new ProjetController(service);

        assertSame(projet, controller.getProjetById(30L));
        assertSame(projets, controller.getAllProjets());
        controller.deleteProjet(30L);

        verify(service).deleteProjet(30L);
    }

    @Test
    void projetDetailleControllerDelegatesReadAssignmentAndDeleteEndpoints() {
        IProjetDetailleService service = mock(IProjetDetailleService.class);
        ProjetDetaille projetDetaille = projetDetaille(
                40L, "API", "Java", 1250.0, LocalDate.of(2026, 12, 3));
        List<ProjetDetaille> projetsDetailles = List.of(projetDetaille);
        when(service.getProjetDetailleById(40L)).thenReturn(projetDetaille);
        when(service.getAllProjetsDetailles()).thenReturn(projetsDetailles);
        when(service.getProjetDetaillesByProjet(30L)).thenReturn(projetsDetailles);
        when(service.assignProjetDetailleToProjet(40L, 30L)).thenReturn(projetDetaille);
        ProjetDetailleController controller = new ProjetDetailleController(service);

        assertSame(projetDetaille, controller.getProjetDetailleById(40L));
        assertSame(projetsDetailles, controller.getAllProjetsDetailles());
        assertSame(projetsDetailles, controller.getProjetDetaillesByProjet(30L));
        assertSame(projetDetaille, controller.assignProjetDetailleToProjet(40L, 30L));
        controller.deleteProjetDetaille(40L);

        verify(service).deleteProjetDetaille(40L);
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
