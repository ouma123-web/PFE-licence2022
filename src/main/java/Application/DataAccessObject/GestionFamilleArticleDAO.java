package Application.DataAccessObject;

import Application.Models.Article;
import Application.Models.FamilleArticle;
import Application.Models.User;
import Application.Repository.ArticleRepository;
import Application.Repository.FamilleArticleRepository;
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
public class GestionFamilleArticleDAO {

    @Autowired
    private FamilleArticleRepository familleArticleRepository;

    @Autowired
    private ArticleRepository articleRepository;


    public Collection<FamilleArticle> RecupererListerFamilleArticles() {
        return familleArticleRepository.findAll();

    }

    public ResponseEntity<?> ajouterFamilleArticle(@RequestBody FamilleArticle familleArticle) {
        FamilleArticle familleArt = new FamilleArticle(familleArticle.getNom(), familleArticle.getType());

        return new ResponseEntity<>(familleArticleRepository.save(familleArt), HttpStatus.OK);
    }


    public ResponseEntity<?> modifierFamilleArticle(@PathVariable("id") String id, @RequestBody FamilleArticle familleArticle) {
        Optional<FamilleArticle> familleArticleOptional = familleArticleRepository.findById(id);
        if (familleArticleOptional.isPresent()) {
            FamilleArticle fArt = familleArticleOptional.get();
            fArt.setNom(familleArticle.getNom());
            fArt.setType(familleArticle.getType());
            return new ResponseEntity<>(familleArticleRepository.save(fArt), HttpStatus.OK);
        } else
            return ResponseEntity.badRequest().body("Erreur de modification");
    }

    public ResponseEntity<?> supprimerFmilleArticle(@PathVariable("id") String id) {
        Optional<Article> articleOptional = articleRepository.findArticleByFamilleArticle_Id(id);
        if (articleOptional.isPresent()) {
            ResponseEntity.badRequest().body("Ce famille article posséde des article, tu peux pas le supprimer!!");
        } else {
            try {
                familleArticleRepository.deleteById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } catch (Exception a) {
                return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            }

        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

}