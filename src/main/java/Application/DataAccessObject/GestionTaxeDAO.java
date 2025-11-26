package Application.DataAccessObject;

import Application.Models.Fournisseur;
import Application.Models.Tarif;
import Application.Models.Taxe;
import Application.Models.User;
import Application.Repository.FournisseurRepository;
import Application.Repository.TaxeRepository;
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
public class GestionTaxeDAO {

    @Autowired
    private TaxeRepository taxeRepository;

    @Autowired
    private FournisseurRepository fournisseurRepository;

    public Collection<Taxe> RecupererListerTaxes() {
        return taxeRepository.findAll();
    }

    public ResponseEntity<?> ajouterTaxe(@RequestBody Taxe taxe) {
            Taxe tax = new Taxe(taxe.getTaux());
            return new ResponseEntity<>(taxeRepository.save(tax), HttpStatus.OK);
        }

    public ResponseEntity<?> modifierTaxe(@PathVariable("id") String id, @RequestBody Taxe taxe) {
        Optional<Taxe> taxeOptional = taxeRepository.findById(id);
        if (taxeOptional.isPresent()) {
            Taxe taxData= taxeOptional.get();
            taxData.setTaux(taxe.getTaux());
            return new ResponseEntity<>(taxeRepository.save(taxData), HttpStatus.OK);
        } else
            return ResponseEntity.badRequest().body("Erreur modifier ");

    }

    public ResponseEntity<?> supprimerTaxe(@PathVariable("id") String id) {
        Optional<Fournisseur> fournisseurOptional = fournisseurRepository.findFournisseurByTaxe_Id(id);
        if (fournisseurOptional.isPresent()) {
            ResponseEntity.badRequest().body(" ce taxe posséde dans fournisseur, tu peux pas le supprimer !!");
        } else {
            try {
                taxeRepository.deleteById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } catch (Exception a) {
                return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            }

        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
