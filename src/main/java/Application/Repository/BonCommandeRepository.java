package Application.Repository;

import Application.Models.BonCommande;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BonCommandeRepository extends MongoRepository<BonCommande, String> {
}
