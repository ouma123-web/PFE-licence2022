package Application.Controllers;

import Application.Models.FamilleArticle;
import Application.Services.GestionFamilleArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/GestionAchat")

public class GestionFamilleArticleController {

    @Autowired
    GestionFamilleArticleService gestionFamilleArticleService;

    @GetMapping("/ListeFamilleArticles")
    public Collection<FamilleArticle> RecupererListerFamilleArticles() {
        return gestionFamilleArticleService.RecupererListerFamilleArticles();
    }

    @PostMapping("/AjouterFamilleArticle")
    public ResponseEntity<?> ajouterFamilleArticle(@RequestBody FamilleArticle familleArticle) {
        return gestionFamilleArticleService.ajouterFamilleArticle(familleArticle);
    }

    @PutMapping("/ModifierFamilleArticle/{id}")
    public ResponseEntity<?> modifierFamilleArticle(@PathVariable("id") String id, @RequestBody FamilleArticle familleArticle) {
        return gestionFamilleArticleService.modifierFamilleArticle(id, familleArticle);
    }

    @DeleteMapping("/SupprimerFamilleArticle/{id}")
    public ResponseEntity<?> supprimerFmilleArticle(@PathVariable("id") String id) {
        return this.gestionFamilleArticleService.supprimerFmilleArticle(id);
    }

}
