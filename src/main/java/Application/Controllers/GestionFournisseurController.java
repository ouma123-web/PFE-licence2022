package Application.Controllers;


import Application.Models.Fournisseur;
import Application.Services.GestionFournisseurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/GestionAchat")
public class GestionFournisseurController {

    @Autowired
    GestionFournisseurService gestionFournisseurService;

    @GetMapping("/ListeFournisseurs")
    public Collection<Fournisseur> RecupererListerFournisseurs() {
        return gestionFournisseurService.RecupererListerFournisseurs();
    }

    @PostMapping("/AjouterFournisseur")
    public ResponseEntity<?> ajouterFournisseur(@RequestBody Fournisseur fournisseur){
        return gestionFournisseurService.ajouterFournisseur(fournisseur);
    }

    @PutMapping("/ModifierFournisseur/{id}")
    public ResponseEntity<?> modifierFournisseur(@PathVariable("id") String id, @RequestBody Fournisseur fournisseur) {
        return gestionFournisseurService.modifierFournisseur(id, fournisseur);
    }

    @DeleteMapping("/SupprimerFournisseur/{id}")
    public ResponseEntity<?> supprimerFournisseur(@PathVariable("id") String id){
        return this.gestionFournisseurService.supprimerFournisseur(id);
    }
}
