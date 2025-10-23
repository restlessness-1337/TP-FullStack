package org.cours;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.cours.modele.Proprietaire;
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
public class ProprietaireControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private ProprietaireRepo proprietaireRepo;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        objectMapper = new ObjectMapper();
        
        // Nettoyer la base de données avant chaque test
        proprietaireRepo.deleteAll();
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    public void testGetAllProprietaires() throws Exception {
        // Créer des propriétaires
        Proprietaire proprietaire1 = new Proprietaire("Ali", "Hassan");
        Proprietaire proprietaire2 = new Proprietaire("Najat", "Bani");
        proprietaireRepo.save(proprietaire1);
        proprietaireRepo.save(proprietaire2);

        mockMvc.perform(get("/proprietaires"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    public void testGetProprietaireById() throws Exception {
        // Créer un propriétaire
        Proprietaire proprietaire = new Proprietaire("Test", "User");
        proprietaireRepo.save(proprietaire);

        mockMvc.perform(get("/proprietaires/{id}", proprietaire.getId()))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.nom").value("Test"))
                .andExpect(jsonPath("$.prenom").value("User"));
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    public void testCreateProprietaire() throws Exception {
        // Créer un propriétaire pour le test
        Proprietaire proprietaire = new Proprietaire("Nouveau", "Proprietaire");
        String proprietaireJson = objectMapper.writeValueAsString(proprietaire);

        mockMvc.perform(post("/proprietaires")
                .contentType(MediaType.APPLICATION_JSON)
                .content(proprietaireJson))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.nom").value("Nouveau"))
                .andExpect(jsonPath("$.prenom").value("Proprietaire"));
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    public void testUpdateProprietaire() throws Exception {
        // Créer un propriétaire
        Proprietaire proprietaire = new Proprietaire("Ancien", "Nom");
        proprietaireRepo.save(proprietaire);
        
        // Modifier le propriétaire
        proprietaire.setNom("Nouveau");
        proprietaire.setPrenom("Prenom");
        String proprietaireJson = objectMapper.writeValueAsString(proprietaire);

        mockMvc.perform(put("/proprietaires/{id}", proprietaire.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(proprietaireJson))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.nom").value("Nouveau"))
                .andExpect(jsonPath("$.prenom").value("Prenom"));
    }

    @Test
    @WithMockUser(username = "user", password = "password")
    public void testDeleteProprietaire() throws Exception {
        // Créer un propriétaire
        Proprietaire proprietaire = new Proprietaire("A", "Supprimer");
        proprietaireRepo.save(proprietaire);

        mockMvc.perform(delete("/proprietaires/{id}", proprietaire.getId()))
                .andExpect(status().isNoContent());

        // Vérifier que le propriétaire a été supprimé
        assertThat(proprietaireRepo.findById(proprietaire.getId())).isEmpty();
    }

    @Test
    public void testUnauthorizedAccess() throws Exception {
        // Test sans authentification - devrait retourner 401
        mockMvc.perform(get("/proprietaires"))
                .andExpect(status().isUnauthorized());
    }
}
