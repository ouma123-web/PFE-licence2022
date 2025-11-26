package Application.Controllers;


import Application.Models.Article;
import Application.Services.GestionArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/GestionAchat")
    public class GestionArticleController{

    @Autowired
    GestionArticleService gestionArticleService;

    @GetMapping("/ListeArticles")
    public Collection<Article> RecupererListerArticles() {
        return gestionArticleService.RecupererListerArticles();
    }

    @PostMapping("/AjouterArticle/{id}")
    public ResponseEntity<?> ajouterArticle(@PathVariable("id") String id, @RequestBody Article article) {
        return gestionArticleService.ajouterArticle(id, article);
    }

    @PutMapping("/ModifierArticle/{id}")
    public ResponseEntity<?> modifierArticle(@PathVariable("id") String id, @RequestBody Article article) {
        return gestionArticleService.modifierArticle(id, article);
    }

    @DeleteMapping("/SupprimerArticle/{id}")
    public ResponseEntity<?> supprimerArticle(@PathVariable("id") String id) {
        return this.gestionArticleService.supprimerArticle(id);
    }
}
