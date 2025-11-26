package Application.Controllers;

import Application.Models.Tarif;
import Application.Services.GestionTarifService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/GestionAchat")
public class GestionTarifController {

    @Autowired
    GestionTarifService gestionTarifService;


    @GetMapping("/ListeTarifs")
    public Collection<Tarif> RecupererListerTarifs() {
        return gestionTarifService.RecupererListerTarifs();
    }


    @PostMapping("/AjouterTarif")
    public ResponseEntity<?> ajouterTarif(@RequestBody Tarif tarif) {
        return gestionTarifService.ajouterTarif(tarif);
    }

    @PutMapping("/ModifierTarif/{id}")
    public ResponseEntity<?> modifierTarif(@PathVariable("id") String id, @RequestBody Tarif tarif) {
        return gestionTarifService.modifierTarif(id, tarif);
    }

    @DeleteMapping("/SupprimerTarif/{id}")
    public ResponseEntity<?> supprimerTarif(@PathVariable("id") String id) {
        return this.gestionTarifService.supprimerTarif(id);
    }

}
