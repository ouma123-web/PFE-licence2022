package Application.Controllers;

import Application.Models.Taxe;
import Application.Services.GestionTaxeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/GestionAchat")
public class GestionTaxeController {

    @Autowired
    GestionTaxeService gestionTaxeService;

    @GetMapping("/ListeTaxes")
    public Collection<Taxe> RecupererListerTaxes() {
        return gestionTaxeService.RecupererListerTaxes();
    }

    @PostMapping("/AjouterTaxe")
    public ResponseEntity<?> ajouterTaxe(@RequestBody Taxe taxe) {
        return gestionTaxeService.ajouterTaxe(taxe);
    }
    @PutMapping("/ModifierTaxe/{id}")
    public ResponseEntity<?> modifierTaxe(@PathVariable("id") String id, @RequestBody Taxe taxe) {
        return gestionTaxeService.modifierTaxe(id, taxe);
    }

    @DeleteMapping("/SupprimerTaxe/{id}")
    public ResponseEntity<?> supprimerTaxe(@PathVariable("id") String id) {
        return this.gestionTaxeService.supprimerTaxe(id);
    }
}
