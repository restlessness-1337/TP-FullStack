package org.cours.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.cours.modele.Proprietaire;
import org.cours.service.ProprietaireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/proprietaires")
@Tag(name = "Propriétaires", description = "API pour la gestion des propriétaires")
public class ProprietaireController {
    
    @Autowired
    private ProprietaireService proprietaireService;
    
    @Operation(summary = "Récupérer tous les propriétaires", description = "Retourne la liste de tous les propriétaires")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Liste des propriétaires récupérée avec succès",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Proprietaire.class)))
    })
    @GetMapping
    public Iterable<Proprietaire> getAllProprietaires() {
        return proprietaireService.getAllProprietaires();
    }
    
    @Operation(summary = "Récupérer un propriétaire par ID", description = "Retourne un propriétaire spécifique par son identifiant")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Propriétaire trouvé",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Proprietaire.class))),
        @ApiResponse(responseCode = "404", description = "Propriétaire non trouvé")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Proprietaire> getProprietaireById(
            @Parameter(description = "ID du propriétaire à récupérer") @PathVariable Long id) {
        Optional<Proprietaire> proprietaire = proprietaireService.getProprietaireById(id);
        return proprietaire.map(ResponseEntity::ok)
                          .orElse(ResponseEntity.notFound().build());
    }
    
    @Operation(summary = "Créer un nouveau propriétaire", description = "Ajoute un nouveau propriétaire à la base de données")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Propriétaire créé avec succès",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Proprietaire.class))),
        @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    public ResponseEntity<Proprietaire> createProprietaire(
            @Parameter(description = "Informations du propriétaire à créer") @RequestBody Proprietaire proprietaire) {
        Proprietaire savedProprietaire = proprietaireService.saveProprietaire(proprietaire);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProprietaire);
    }
    
    @Operation(summary = "Mettre à jour un propriétaire", description = "Met à jour les informations d'un propriétaire existant")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Propriétaire mis à jour avec succès",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Proprietaire.class))),
        @ApiResponse(responseCode = "404", description = "Propriétaire non trouvé"),
        @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Proprietaire> updateProprietaire(
            @Parameter(description = "ID du propriétaire à mettre à jour") @PathVariable Long id, 
            @Parameter(description = "Nouvelles informations du propriétaire") @RequestBody Proprietaire proprietaireDetails) {
        Proprietaire updatedProprietaire = proprietaireService.updateProprietaire(id, proprietaireDetails);
        if (updatedProprietaire != null) {
            return ResponseEntity.ok(updatedProprietaire);
        }
        return ResponseEntity.notFound().build();
    }
    
    @Operation(summary = "Supprimer un propriétaire", description = "Supprime un propriétaire de la base de données")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Propriétaire supprimé avec succès"),
        @ApiResponse(responseCode = "404", description = "Propriétaire non trouvé")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProprietaire(
            @Parameter(description = "ID du propriétaire à supprimer") @PathVariable Long id) {
        proprietaireService.deleteProprietaire(id);
        return ResponseEntity.noContent().build();
    }
}
