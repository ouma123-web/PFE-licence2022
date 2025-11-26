package Application.Services;

import Application.DataAccessObject.GestionFamilleArticleDAO;
import Application.Models.FamilleArticle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collection;

@Service
public class GestionFamilleArticleService {

    @Autowired
    private GestionFamilleArticleDAO gestionFamilleArticleDAO;


    public Collection<FamilleArticle> RecupererListerFamilleArticles() {
        return gestionFamilleArticleDAO.RecupererListerFamilleArticles();
    }

    public ResponseEntity<?> ajouterFamilleArticle(@RequestBody FamilleArticle familleArticle) {
        return gestionFamilleArticleDAO.ajouterFamilleArticle(familleArticle);
    }

    public ResponseEntity<?> modifierFamilleArticle(@PathVariable("id") String id, @RequestBody FamilleArticle familleArticle) {
        return gestionFamilleArticleDAO.modifierFamilleArticle(id, familleArticle);
    }

    public ResponseEntity<?> supprimerFmilleArticle(@PathVariable("id") String id) {
        return this.gestionFamilleArticleDAO.supprimerFmilleArticle(id);
    }
}
