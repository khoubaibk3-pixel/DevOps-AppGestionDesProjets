package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ServiceImplementationTests {

    @Test
    void entrepriseServiceDelegatesAllOperations() {
        EntrepriseRepository repository = mock(EntrepriseRepository.class);
        EntrepriseServiceImpl service = new EntrepriseServiceImpl(repository);
        Entreprise entreprise = new Entreprise();
        List<Entreprise> entreprises = List.of(entreprise);
        when(repository.save(entreprise)).thenReturn(entreprise);
        when(repository.findById(1L)).thenReturn(Optional.of(entreprise));
        when(repository.findAll()).thenReturn(entreprises);

        assertSame(entreprise, service.addEntreprise(entreprise));
        assertSame(entreprise, service.updateEntreprise(entreprise));
        service.deleteEntreprise(1L);
        assertSame(entreprise, service.getEntrepriseById(1L));
        assertNull(service.getEntrepriseById(2L));
        assertSame(entreprises, service.getAllEntreprises());

        verify(repository, times(2)).save(entreprise);
        verify(repository).deleteById(1L);
    }

    @Test
    void equipeServiceDelegatesAllOperations() {
        EquipeRepository equipeRepository = mock(EquipeRepository.class);
        EntrepriseRepository entrepriseRepository = mock(EntrepriseRepository.class);
        ProjetRepository projetRepository = mock(ProjetRepository.class);
        EquipeServiceImpl service =
                new EquipeServiceImpl(equipeRepository, entrepriseRepository, projetRepository);
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();
        Projet projet = new Projet();
        List<Equipe> equipes = List.of(equipe);
        when(equipeRepository.save(equipe)).thenReturn(equipe);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(equipeRepository.findById(2L)).thenReturn(Optional.empty());
        when(equipeRepository.findAll()).thenReturn(equipes);
        when(equipeRepository.findByEntrepriseId(3L)).thenReturn(equipes);
        when(entrepriseRepository.findById(3L)).thenReturn(Optional.of(entreprise));
        when(projetRepository.findById(4L)).thenReturn(Optional.of(projet));

        assertSame(equipe, service.addEquipe(equipe));
        assertSame(equipe, service.updateEquipe(equipe));
        service.deleteEquipe(1L);
        assertSame(equipe, service.getEquipeById(1L));
        assertNull(service.getEquipeById(2L));
        assertSame(equipes, service.getAllEquipes());
        assertSame(equipes, service.getEquipesByEntreprise(3L));
        assertSame(equipe, service.assignEquipeToEntreprise(1L, 3L));
        assertSame(entreprise, equipe.getEntreprise());
        assertSame(equipe, service.assignEquipeToProjet(1L, 4L));
        assertEquals(List.of(projet), equipe.getProjets());

        verify(equipeRepository, times(4)).save(equipe);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void projetServiceDelegatesAllOperations() {
        ProjetRepository repository = mock(ProjetRepository.class);
        ProjetServiceImpl service = new ProjetServiceImpl(repository);
        Projet projet = new Projet();
        List<Projet> projets = List.of(projet);
        when(repository.save(projet)).thenReturn(projet);
        when(repository.findById(1L)).thenReturn(Optional.of(projet));
        when(repository.findAll()).thenReturn(projets);

        assertSame(projet, service.addProjet(projet));
        assertSame(projet, service.updateProjet(projet));
        service.deleteProjet(1L);
        assertSame(projet, service.getProjetById(1L));
        assertNull(service.getProjetById(2L));
        assertSame(projets, service.getAllProjets());

        verify(repository, times(2)).save(projet);
        verify(repository).deleteById(1L);
    }

    @Test
    void projetDetailleServiceDelegatesAllOperations() {
        ProjetDetailleRepository detailleRepository = mock(ProjetDetailleRepository.class);
        ProjetRepository projetRepository = mock(ProjetRepository.class);
        ProjetDetailleServiceImpl service =
                new ProjetDetailleServiceImpl(detailleRepository, projetRepository);
        ProjetDetaille projetDetaille = new ProjetDetaille();
        Projet projet = new Projet();
        List<ProjetDetaille> projetsDetailles = List.of(projetDetaille);
        when(detailleRepository.save(projetDetaille)).thenReturn(projetDetaille);
        when(detailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));
        when(detailleRepository.findAll()).thenReturn(projetsDetailles);
        when(detailleRepository.findByProjetId(2L)).thenReturn(projetsDetailles);
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));

        assertSame(projetDetaille, service.addProjetDetaille(projetDetaille));
        assertSame(projetDetaille, service.updateProjetDetaille(projetDetaille));
        service.deleteProjetDetaille(1L);
        assertSame(projetDetaille, service.getProjetDetailleById(1L));
        assertNull(service.getProjetDetailleById(3L));
        assertSame(projetsDetailles, service.getAllProjetsDetailles());
        assertSame(projetsDetailles, service.getProjetDetaillesByProjet(2L));
        assertSame(projetDetaille, service.assignProjetDetailleToProjet(1L, 2L));
        assertSame(projet, projetDetaille.getProjet());

        verify(detailleRepository, times(3)).save(projetDetaille);
        verify(detailleRepository).deleteById(1L);
    }
}
