package Application.Services;


import Application.DataAccessObject.GestionArticleDAO;
import Application.Models.Article;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collection;

@Service
public class GestionArticleService
{

    @Autowired
    private GestionArticleDAO gestionArticleDAO;

    public Collection<Article> RecupererListerArticles() {
        return gestionArticleDAO.RecupererListerArticles();
    }


    public ResponseEntity<?> ajouterArticle(@PathVariable("id") String id, @RequestBody Article article) {
        return gestionArticleDAO.ajouterArticle(id,article);

    }

    public ResponseEntity<?> modifierArticle(@PathVariable("id") String id, @RequestBody Article article) {
        return gestionArticleDAO.modifierArticle(id, article);
    }
    public ResponseEntity<?> supprimerArticle(@PathVariable("id") String id) {
        return this.gestionArticleDAO.supprimerArticle(id);
    }

    }
