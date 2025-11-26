package Application.Repository;


import Application.Models.Tarif;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface TarifRepository extends MongoRepository<Tarif, String> {

Optional<Tarif> findTarifByFournisseur_Id(String id);
Optional<Tarif> findTarifByArticle_Id(String id);
}
