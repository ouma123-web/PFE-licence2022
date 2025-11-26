package Application.DataAccessObject;

import Application.Models.Article;
import Application.Models.ElementFacturation;
import Application.Models.Fournisseur;
import Application.Models.User;
import Application.Repository.ElementFacturationRepository;
import Application.Repository.FournisseurRepository;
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
public class GestionElementFacturationDAO {
    @Autowired
    private ElementFacturationRepository elementFacturationRepository;

    @Autowired
    private FournisseurRepository fournisseurRepository;

    public Collection<ElementFacturation> RecupererListerElementFacturation() {
        return elementFacturationRepository.findAll();
    }

    public ResponseEntity<?> ajouterElementFacturation(@RequestBody ElementFacturation elementFacturation) {
            ElementFacturation elementFacturation1 = new ElementFacturation(elementFacturation.getMontant());
            return new ResponseEntity<>(elementFacturationRepository.save(elementFacturation1), HttpStatus.OK);
        }

        public ResponseEntity<?> modifierElementFacturation(@PathVariable("id") String id, @RequestBody ElementFacturation elementFacturation) {
            Optional<ElementFacturation> elementFacturationOptional = elementFacturationRepository.findById(id);
            if (elementFacturationOptional.isPresent()) {
                ElementFacturation elementFacturation1 = elementFacturationOptional.get();
                elementFacturation1.setMontant(elementFacturation.getMontant());
                return new ResponseEntity<>(elementFacturationRepository.save(elementFacturation1), HttpStatus.OK);
            } else
                return ResponseEntity.badRequest().body("Erreur de modification");
        }

    public ResponseEntity<?> supprimerElementFacturation(@PathVariable("id") String id) {
        Optional<Fournisseur> fournisseurOptional = fournisseurRepository.findFournisseurByElementFacturation_id(id);
        if (fournisseurOptional.isPresent()) {
            ResponseEntity.badRequest().body("ce element facturation posséde dans fournisseur, tu peux pas le supprimer !!");
        } else {
            try {
                elementFacturationRepository.deleteById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            } catch (Exception a) {
                return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
