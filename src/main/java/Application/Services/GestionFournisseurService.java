package Application.Services;

import Application.DataAccessObject.GestionFournisseurDAO;
import Application.Models.Fournisseur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collection;

@Service
public class GestionFournisseurService {

    @Autowired
    private GestionFournisseurDAO gestionFournisseurDAO;


    public Collection<Fournisseur> RecupererListerFournisseurs() {
        return gestionFournisseurDAO.RecupererListerFournisseurs();
    }


    public ResponseEntity<?> ajouterFournisseur(@RequestBody Fournisseur fournisseur) {
        return gestionFournisseurDAO.ajouterFournisseur(fournisseur);
    }
    public ResponseEntity<?> modifierFournisseur(@PathVariable("id") String id, @RequestBody Fournisseur fournisseur) {
        return gestionFournisseurDAO.modifierFournisseur(id, fournisseur);
    }

    public ResponseEntity<?> supprimerFournisseur(@PathVariable("id") String id) {
        return this.gestionFournisseurDAO.supprimerFournisseur(id);
    }
}
