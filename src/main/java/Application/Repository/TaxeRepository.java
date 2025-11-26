package Application.Repository;

import Application.Models.Taxe;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TaxeRepository extends MongoRepository<Taxe, String> {
}
