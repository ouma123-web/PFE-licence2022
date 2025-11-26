package Application.Repository;

import Application.Models.Article;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ArticleRepository extends MongoRepository<Article, String> {

    Optional<Article> findArticleByFamilleArticle_Id(String id);

}
