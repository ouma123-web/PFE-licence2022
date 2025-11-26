package Application.Repository;

import Application.Models.DemandeAchatCorps;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DemandeAchatCorpsRepository extends MongoRepository<DemandeAchatCorps, String> {
}
