package Application.Controllers;

import Application.Models.ElementFacturation;
import Application.Services.GestionElementFacturationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/GestionAchat")
public class GestionElementFacturationController {


    @Autowired
    GestionElementFacturationService gestionElementFacturationService;

    @GetMapping("/ListeElementFacturation")
    public Collection<ElementFacturation> RecupererListerElementFacturation() {
        return gestionElementFacturationService.RecupererListerElementFacturation();
    }


    @PostMapping("/AjouterElementFacturation")
    public ResponseEntity<?> ajouterElementFacturation(@RequestBody ElementFacturation elementFacturation) {
        return gestionElementFacturationService.ajouterElementFacturation(elementFacturation);
    }

    @PutMapping("/ModifierElementFacturation/{id}")
    public ResponseEntity<?> modifierElementFacturation(@PathVariable("id") String id, @RequestBody ElementFacturation elementFacturation) {
        return gestionElementFacturationService.modifierElementFacturation(id, elementFacturation);
    }
    @DeleteMapping("/SupprimerElementFacturation/{id}")
    public ResponseEntity<?> supprimerElementFacturation(@PathVariable("id") String id) {
        return this.gestionElementFacturationService.supprimerElementFacturation(id);
    }
}
