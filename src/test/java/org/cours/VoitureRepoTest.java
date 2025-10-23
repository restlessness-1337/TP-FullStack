package org.cours;

import static org.assertj.core.api.Assertions.assertThat;

import org.cours.modele.Proprietaire;
import org.cours.modele.Voiture;
import org.cours.modele.VoitureRepo;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;
import java.util.Optional;

@RunWith(SpringRunner.class)
@DataJpaTest
//Si le test concerne uniquement les composantes JPA
//Lorsque cette annotation est utilisée, H2, Hibernate et Spring Data sont configurés
//automatiquement pour le test.
public class VoitureRepoTest {

    @Autowired
    private TestEntityManager entityManager;
    //TestEntityManager est utilisée pour manipuler les entités persistantes

    @Autowired
    VoitureRepo voitureRepo;

    @Test
    public void ajouterVoiture() {
        // Créer un propriétaire d'abord
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        entityManager.persistAndFlush(proprietaire);
        
        Voiture voiture = new Voiture("MiolaCar", "Uber", "Blanche", "M-2020", 2021, 180000, proprietaire);
        entityManager.persistAndFlush(voiture);
        //permet de faire persister ce tuple de l'entité Voiture
        assertThat(voiture.getId()).isNotNull();
        //permet de tester qu'un tuple de Voiture a bien été ajoutée en mémoire H2
    }

    @Test
    public void supprimerVoiture() {
        // Créer un propriétaire d'abord
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        entityManager.persistAndFlush(proprietaire);
        
        entityManager.persistAndFlush(new Voiture("MiolaCar", "Uber", "Blanche", "M-2020", 2021, 180000, proprietaire));
        entityManager.persistAndFlush(new Voiture("MiniCooper", "Uber", "Rouge", "C-2020", 2021, 180000, proprietaire));
        voitureRepo.deleteAll();
        assertThat(voitureRepo.findAll()).isEmpty();
        //permet de tester si tous les tuples ont été supprimés
    }

    @Test
    public void trouverVoitureParId() {
        // Créer un propriétaire d'abord
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        entityManager.persistAndFlush(proprietaire);
        
        Voiture voiture = new Voiture("BMW", "X5", "Noir", "B-2023", 2023, 250000, proprietaire);
        entityManager.persistAndFlush(voiture);
        
        Optional<Voiture> voitureTrouvee = voitureRepo.findById(voiture.getId());
        assertThat(voitureTrouvee).isPresent();
        assertThat(voitureTrouvee.get().getMarque()).isEqualTo("BMW");
    }

    @Test
    public void trouverVoituresParMarque() {
        // Créer un propriétaire d'abord
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        entityManager.persistAndFlush(proprietaire);
        
        entityManager.persistAndFlush(new Voiture("Toyota", "Corolla", "Blanche", "T-2020", 2020, 150000, proprietaire));
        entityManager.persistAndFlush(new Voiture("Toyota", "Camry", "Rouge", "T-2021", 2021, 180000, proprietaire));
        entityManager.persistAndFlush(new Voiture("Honda", "Civic", "Bleu", "H-2022", 2022, 160000, proprietaire));
        
        List<Voiture> voituresToyota = voitureRepo.findByMarque("Toyota");
        assertThat(voituresToyota).hasSize(2);
        assertThat(voituresToyota.get(0).getMarque()).isEqualTo("Toyota");
        assertThat(voituresToyota.get(1).getMarque()).isEqualTo("Toyota");
    }

    @Test
    public void trouverVoituresParCouleur() {
        // Créer un propriétaire d'abord
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        entityManager.persistAndFlush(proprietaire);
        
        entityManager.persistAndFlush(new Voiture("Ford", "Fiesta", "Rouge", "F-2020", 2020, 120000, proprietaire));
        entityManager.persistAndFlush(new Voiture("BMW", "X3", "Rouge", "B-2021", 2021, 200000, proprietaire));
        entityManager.persistAndFlush(new Voiture("Audi", "A4", "Blanc", "A-2022", 2022, 180000, proprietaire));
        
        List<Voiture> voituresRouges = voitureRepo.findByCouleur("Rouge");
        assertThat(voituresRouges).hasSize(2);
        assertThat(voituresRouges.get(0).getCouleur()).isEqualTo("Rouge");
        assertThat(voituresRouges.get(1).getCouleur()).isEqualTo("Rouge");
    }

    @Test
    public void mettreAJourVoiture() {
        // Créer un propriétaire d'abord
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        entityManager.persistAndFlush(proprietaire);
        
        Voiture voiture = new Voiture("Tesla", "Model 3", "Blanc", "T-2023", 2023, 300000, proprietaire);
        entityManager.persistAndFlush(voiture);
        
        // Modifier la voiture
        voiture.setCouleur("Noir");
        voiture.setPrix(320000);
        entityManager.persistAndFlush(voiture);
        
        Optional<Voiture> voitureModifiee = voitureRepo.findById(voiture.getId());
        assertThat(voitureModifiee).isPresent();
        assertThat(voitureModifiee.get().getCouleur()).isEqualTo("Noir");
        assertThat(voitureModifiee.get().getPrix()).isEqualTo(320000);
    }

    @Test
    public void compterVoitures() {
        // Créer un propriétaire d'abord
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        entityManager.persistAndFlush(proprietaire);
        
        entityManager.persistAndFlush(new Voiture("Volkswagen", "Golf", "Gris", "V-2020", 2020, 140000, proprietaire));
        entityManager.persistAndFlush(new Voiture("Peugeot", "308", "Bleu", "P-2021", 2021, 130000, proprietaire));
        
        long nombreVoitures = voitureRepo.count();
        assertThat(nombreVoitures).isEqualTo(2);
    }
}
