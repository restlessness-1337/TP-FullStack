package org.cours.service;

import org.cours.modele.Proprietaire;
import org.cours.modele.ProprietaireRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProprietaireService {
    
    @Autowired
    private ProprietaireRepo proprietaireRepo;
    
    public Iterable<Proprietaire> getAllProprietaires() {
        return proprietaireRepo.findAll();
    }
    
    public Optional<Proprietaire> getProprietaireById(Long id) {
        return proprietaireRepo.findById(id);
    }
    
    public Proprietaire saveProprietaire(Proprietaire proprietaire) {
        return proprietaireRepo.save(proprietaire);
    }
    
    public Proprietaire updateProprietaire(Long id, Proprietaire proprietaireDetails) {
        Optional<Proprietaire> optionalProprietaire = proprietaireRepo.findById(id);
        if (optionalProprietaire.isPresent()) {
            Proprietaire proprietaire = optionalProprietaire.get();
            proprietaire.setNom(proprietaireDetails.getNom());
            proprietaire.setPrenom(proprietaireDetails.getPrenom());
            return proprietaireRepo.save(proprietaire);
        }
        return null;
    }
    
    public void deleteProprietaire(Long id) {
        proprietaireRepo.deleteById(id);
    }
}
