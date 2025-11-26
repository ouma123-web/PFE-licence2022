package Application.Repository;

import Application.Models.FamilleArticle;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FamilleArticleRepository extends MongoRepository<FamilleArticle, String> {
}
