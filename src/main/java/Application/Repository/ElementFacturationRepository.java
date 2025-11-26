package Application.Repository;

import Application.Models.ElementFacturation;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ElementFacturationRepository extends MongoRepository<ElementFacturation, String> {
}
