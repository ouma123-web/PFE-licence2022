package Application.Repository;

import Application.Models.Fournisseur;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface FournisseurRepository extends MongoRepository<Fournisseur, String> {

    Optional<Fournisseur> findFournisseurByTaxe_Id(String id);
    Optional<Fournisseur> findFournisseurByElementFacturation_id(String id);
}
