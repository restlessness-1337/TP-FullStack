package org.cours;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.cours.modele.Proprietaire;
import org.cours.modele.Voiture;
import org.cours.modele.VoitureRepo;
import org.cours.modele.ProprietaireRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.fasterxml.jackson.databind.ObjectMapper;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureWebMvc
public class VoitureControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private VoitureRepo voitureRepo;

    @Autowired
    private ProprietaireRepo proprietaireRepo;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        objectMapper = new ObjectMapper();
        
        // Nettoyer la base de données avant chaque test
        voitureRepo.deleteAll();
        proprietaireRepo.deleteAll();
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    public void testGetAllVoitures() throws Exception {
        // Créer un propriétaire
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        proprietaireRepo.save(proprietaire);
        
        // Créer des voitures
        Voiture voiture1 = new Voiture("Toyota", "Corolla", "Blanche", "T-2020", 2020, 150000, proprietaire);
        Voiture voiture2 = new Voiture("Honda", "Civic", "Rouge", "H-2021", 2021, 160000, proprietaire);
        voitureRepo.save(voiture1);
        voitureRepo.save(voiture2);

        mockMvc.perform(get("/voitures"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    public void testGetVoitureById() throws Exception {
        // Créer un propriétaire
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        proprietaireRepo.save(proprietaire);
        
        // Créer une voiture
        Voiture voiture = new Voiture("BMW", "X5", "Noir", "B-2023", 2023, 250000, proprietaire);
        voitureRepo.save(voiture);

        mockMvc.perform(get("/voitures/{id}", voiture.getId()))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.marque").value("BMW"))
                .andExpect(jsonPath("$.modele").value("X5"))
                .andExpect(jsonPath("$.couleur").value("Noir"));
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    public void testCreateVoiture() throws Exception {
        // Créer un propriétaire
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        proprietaireRepo.save(proprietaire);
        
        // Créer une voiture pour le test
        Voiture voiture = new Voiture("Tesla", "Model 3", "Blanc", "T-2023", 2023, 300000, proprietaire);
        String voitureJson = objectMapper.writeValueAsString(voiture);

        mockMvc.perform(post("/voitures")
                .contentType(MediaType.APPLICATION_JSON)
                .content(voitureJson))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.marque").value("Tesla"))
                .andExpect(jsonPath("$.modele").value("Model 3"));
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    public void testUpdateVoiture() throws Exception {
        // Créer un propriétaire
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        proprietaireRepo.save(proprietaire);
        
        // Créer une voiture
        Voiture voiture = new Voiture("Ford", "Mustang", "Rouge", "F-2022", 2022, 200000, proprietaire);
        voitureRepo.save(voiture);
        
        // Modifier la voiture
        voiture.setCouleur("Noir");
        voiture.setPrix(220000);
        String voitureJson = objectMapper.writeValueAsString(voiture);

        mockMvc.perform(put("/voitures/{id}", voiture.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(voitureJson))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.couleur").value("Noir"))
                .andExpect(jsonPath("$.prix").value(220000));
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    public void testDeleteVoiture() throws Exception {
        // Créer un propriétaire
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        proprietaireRepo.save(proprietaire);
        
        // Créer une voiture
        Voiture voiture = new Voiture("Audi", "A4", "Gris", "A-2021", 2021, 180000, proprietaire);
        voitureRepo.save(voiture);

        mockMvc.perform(delete("/voitures/{id}", voiture.getId()))
                .andExpect(status().isNoContent());

        // Vérifier que la voiture a été supprimée
        assertThat(voitureRepo.findById(voiture.getId())).isEmpty();
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    public void testSearchVoituresByMarque() throws Exception {
        // Créer un propriétaire
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        proprietaireRepo.save(proprietaire);
        
        // Créer des voitures
        Voiture voiture1 = new Voiture("Toyota", "Corolla", "Blanche", "T-2020", 2020, 150000, proprietaire);
        Voiture voiture2 = new Voiture("Toyota", "Camry", "Rouge", "T-2021", 2021, 180000, proprietaire);
        Voiture voiture3 = new Voiture("Honda", "Civic", "Bleu", "H-2022", 2022, 160000, proprietaire);
        voitureRepo.save(voiture1);
        voitureRepo.save(voiture2);
        voitureRepo.save(voiture3);

        mockMvc.perform(get("/voitures/search/marque")
                .param("marque", "Toyota"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].marque").value("Toyota"))
                .andExpect(jsonPath("$[1].marque").value("Toyota"));
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    public void testSearchVoituresByCouleur() throws Exception {
        // Créer un propriétaire
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        proprietaireRepo.save(proprietaire);
        
        // Créer des voitures
        Voiture voiture1 = new Voiture("BMW", "X3", "Rouge", "B-2020", 2020, 200000, proprietaire);
        Voiture voiture2 = new Voiture("Audi", "Q5", "Rouge", "A-2021", 2021, 220000, proprietaire);
        Voiture voiture3 = new Voiture("Mercedes", "C-Class", "Blanc", "M-2022", 2022, 190000, proprietaire);
        voitureRepo.save(voiture1);
        voitureRepo.save(voiture2);
        voitureRepo.save(voiture3);

        mockMvc.perform(get("/voitures/search/couleur")
                .param("couleur", "Rouge"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].couleur").value("Rouge"))
                .andExpect(jsonPath("$[1].couleur").value("Rouge"));
    }

    @Test
    public void testUnauthorizedAccess() throws Exception {
        // Test sans authentification - devrait retourner 401
        mockMvc.perform(get("/voitures"))
                .andExpect(status().isUnauthorized());
    }
}
