package org.cours.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.cours.modele.Voiture;
import org.cours.service.VoitureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/voitures")
@Tag(name = "Voitures", description = "API pour la gestion des voitures")
public class VoitureController {
    
    @Autowired
    private VoitureService voitureService;
    
    @Operation(summary = "Récupérer toutes les voitures", description = "Retourne la liste de toutes les voitures")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Liste des voitures récupérée avec succès",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Voiture.class)))
    })
    @GetMapping
    public Iterable<Voiture> getAllVoitures() {
        return voitureService.getAllVoitures();
    }
    
    @Operation(summary = "Récupérer une voiture par ID", description = "Retourne une voiture spécifique par son identifiant")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Voiture trouvée",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Voiture.class))),
        @ApiResponse(responseCode = "404", description = "Voiture non trouvée")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Voiture> getVoitureById(
            @Parameter(description = "ID de la voiture à récupérer") @PathVariable Long id) {
        Optional<Voiture> voiture = voitureService.getVoitureById(id);
        return voiture.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }
    
    @Operation(summary = "Créer une nouvelle voiture", description = "Ajoute une nouvelle voiture à la base de données")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Voiture créée avec succès",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Voiture.class))),
        @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    public ResponseEntity<Voiture> createVoiture(
            @Parameter(description = "Informations de la voiture à créer") @RequestBody Voiture voiture) {
        Voiture savedVoiture = voitureService.saveVoiture(voiture);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedVoiture);
    }
    
    @Operation(summary = "Mettre à jour une voiture", description = "Met à jour les informations d'une voiture existante")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Voiture mise à jour avec succès",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Voiture.class))),
        @ApiResponse(responseCode = "404", description = "Voiture non trouvée"),
        @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Voiture> updateVoiture(
            @Parameter(description = "ID de la voiture à mettre à jour") @PathVariable Long id, 
            @Parameter(description = "Nouvelles informations de la voiture") @RequestBody Voiture voitureDetails) {
        Voiture updatedVoiture = voitureService.updateVoiture(id, voitureDetails);
        if (updatedVoiture != null) {
            return ResponseEntity.ok(updatedVoiture);
        }
        return ResponseEntity.notFound().build();
    }
    
    @Operation(summary = "Supprimer une voiture", description = "Supprime une voiture de la base de données")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Voiture supprimée avec succès"),
        @ApiResponse(responseCode = "404", description = "Voiture non trouvée")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVoiture(
            @Parameter(description = "ID de la voiture à supprimer") @PathVariable Long id) {
        voitureService.deleteVoiture(id);
        return ResponseEntity.noContent().build();
    }
    
    @Operation(summary = "Rechercher des voitures par marque", description = "Retourne toutes les voitures d'une marque spécifique")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Liste des voitures trouvées",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Voiture.class)))
    })
    @GetMapping("/search/marque")
    public Iterable<Voiture> getVoituresByMarque(
            @Parameter(description = "Marque de la voiture à rechercher") @RequestParam String marque) {
        return voitureService.getVoituresByMarque(marque);
    }
    
    @Operation(summary = "Rechercher des voitures par couleur", description = "Retourne toutes les voitures d'une couleur spécifique")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Liste des voitures trouvées",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Voiture.class)))
    })
    @GetMapping("/search/couleur")
    public Iterable<Voiture> getVoituresByCouleur(
            @Parameter(description = "Couleur de la voiture à rechercher") @RequestParam String couleur) {
        return voitureService.getVoituresByCouleur(couleur);
    }
    
    @Operation(summary = "Rechercher des voitures par année", description = "Retourne toutes les voitures d'une année spécifique")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Liste des voitures trouvées",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Voiture.class)))
    })
    @GetMapping("/search/annee")
    public Iterable<Voiture> getVoituresByAnnee(
            @Parameter(description = "Année de la voiture à rechercher") @RequestParam int annee) {
        return voitureService.getVoituresByAnnee(annee);
    }
}
