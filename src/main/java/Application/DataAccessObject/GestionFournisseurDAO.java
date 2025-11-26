package Application.DataAccessObject;

import Application.Models.Article;
import Application.Models.Fournisseur;
import Application.Models.Tarif;
import Application.Models.User;
import Application.Repository.FournisseurRepository;
import Application.Repository.TarifRepository;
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
public class GestionFournisseurDAO {

    @Autowired
    private FournisseurRepository fournisseurRepository;

    @Autowired
    private TarifRepository tarifRepository;


    public Collection<Fournisseur> RecupererListerFournisseurs() {
        return fournisseurRepository.findAll();
    }

    public ResponseEntity<?> ajouterFournisseur(@RequestBody Fournisseur fournisseur) {
            Fournisseur fournisseur1 = new Fournisseur(fournisseur.getNomFournisseur(), fournisseur.getAdresseFournisseur(), fournisseur.getEmailFournisseur(), fournisseur.getMatriculeFournisseur(), fournisseur.getCategoriesFournisseur(),fournisseur.getFax(), fournisseur.getPaysFournisseur(), fournisseur.getDevise(), fournisseur.getElementFacturation(),fournisseur.getTaxe());
            return new ResponseEntity<>(fournisseurRepository.save(fournisseur1), HttpStatus.OK);
    }

    public ResponseEntity<?> modifierFournisseur(@PathVariable("id") String id, @RequestBody Fournisseur fournisseur) {
        Optional<Fournisseur> fournisseurOptional = fournisseurRepository.findById(id);
        if (fournisseurOptional.isPresent()) {
            Fournisseur fournisseur1 = fournisseurOptional.get();
            fournisseur1.setNomFournisseur(fournisseur.getNomFournisseur());
            fournisseur1.setEmailFournisseur(fournisseur.getEmailFournisseur());
            fournisseur1.setPaysFournisseur(fournisseur.getPaysFournisseur());
            fournisseur1.setAdresseFournisseur(fournisseur.getAdresseFournisseur());
            fournisseur1.setCategoriesFournisseur(fournisseur.getCategoriesFournisseur());
            fournisseur1.setMatriculeFournisseur(fournisseur.getMatriculeFournisseur());
            fournisseur1.setTaxe(fournisseur.getTaxe());
            fournisseur1.setDevise(fournisseur.getDevise());
            fournisseur1.setElementFacturation(fournisseur.getElementFacturation());
            fournisseur1.setTaxe(fournisseur.getTaxe());
            return new ResponseEntity<>(fournisseurRepository.save(fournisseur1), HttpStatus.OK);
        } else
            return ResponseEntity.badRequest().body("Erreur de modification ");
    }

    public ResponseEntity<?> supprimerFournisseur(@PathVariable("id") String id) {
        Optional<Tarif> tarifOptional = tarifRepository.findTarifByFournisseur_Id(id);
        if (tarifOptional.isPresent()) {
            ResponseEntity.badRequest().body("ce fournisseur posséde dans tarif, tu peux pas le supprimer !!");
        } else {
            try {
                fournisseurRepository.deleteById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } catch (Exception a) {
                return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
