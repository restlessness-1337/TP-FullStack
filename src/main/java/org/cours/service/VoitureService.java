package org.cours.service;

import org.cours.modele.Voiture;
import org.cours.modele.VoitureRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class VoitureService {
    
    @Autowired
    private VoitureRepo voitureRepo;
    
    public Iterable<Voiture> getAllVoitures() {
        return voitureRepo.findAll();
    }
    
    public Optional<Voiture> getVoitureById(Long id) {
        return voitureRepo.findById(id);
    }
    
    public Voiture saveVoiture(Voiture voiture) {
        return voitureRepo.save(voiture);
    }
    
    public Voiture updateVoiture(Long id, Voiture voitureDetails) {
        Optional<Voiture> optionalVoiture = voitureRepo.findById(id);
        if (optionalVoiture.isPresent()) {
            Voiture voiture = optionalVoiture.get();
            voiture.setMarque(voitureDetails.getMarque());
            voiture.setModele(voitureDetails.getModele());
            voiture.setCouleur(voitureDetails.getCouleur());
            voiture.setImmatricule(voitureDetails.getImmatricule());
            voiture.setAnnee(voitureDetails.getAnnee());
            voiture.setPrix(voitureDetails.getPrix());
            voiture.setProprietaire(voitureDetails.getProprietaire());
            return voitureRepo.save(voiture);
        }
        return null;
    }
    
    public void deleteVoiture(Long id) {
        voitureRepo.deleteById(id);
    }
    
    public Iterable<Voiture> getVoituresByMarque(String marque) {
        return voitureRepo.findByMarque(marque);
    }
    
    public Iterable<Voiture> getVoituresByCouleur(String couleur) {
        return voitureRepo.findByCouleur(couleur);
    }
    
    public Iterable<Voiture> getVoituresByAnnee(int annee) {
        return voitureRepo.findByAnnee(annee);
    }
}
