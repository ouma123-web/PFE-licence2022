package Application.DataAccessObject;


import Application.Models.Article;
import Application.Models.Tarif;
import Application.Models.User;
import Application.Repository.ArticleRepository;
import Application.Repository.TarifRepository;
import Application.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collection;
import java.util.Optional;

@Component
public class GestionArticleDAO {


    @Autowired
    private ArticleRepository articleRepository;

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TarifRepository tarifRepository;

    public Collection<Article> RecupererListerArticles() {
        return articleRepository.findAll();
    }


    public ResponseEntity<?> ajouterArticle(@PathVariable("id") String id, @RequestBody Article article) {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            Article art = new Article(article.getNomArticle());
            art.setFamilleArticle(article.getFamilleArticle());
            art.setUser(user);
            return new ResponseEntity<>(articleRepository.save(art), HttpStatus.OK);
        } else
            return ResponseEntity.badRequest().body("Erreur d'ajout ");
    }
    public ResponseEntity<?> modifierArticle(@PathVariable("id") String id, @RequestBody Article article) {
            Optional<Article> articleOptional = articleRepository.findById(id);
            if(articleOptional.isPresent()) {
                Article art = articleOptional.get();
                art.setNomArticle(article.getNomArticle());
                art.setFamilleArticle(article.getFamilleArticle());
                return new ResponseEntity<>(articleRepository.save(art), HttpStatus.OK);
            }

            else
                return ResponseEntity.badRequest().body("Erreur de modifiction ");

    }

    public ResponseEntity<?> supprimerArticle(@PathVariable("id") String id) {
        Optional<Tarif> tarifOptional = tarifRepository.findTarifByArticle_Id(id);
        if (tarifOptional.isPresent()) {
            ResponseEntity.badRequest().body("ce article posséde dans tarif, tu peux pas le supprimer !!");
        } else {
            try {
                articleRepository.deleteById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } catch (Exception a) {
                return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
