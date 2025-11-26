package Application.DataAccessObject;


import Application.Models.Tarif;

import Application.Repository.TarifRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collection;
import java.util.Optional;

@Component
public class GestionTarifDAO {

    @Autowired
    private TarifRepository tarifRepository;


    public Collection<Tarif> RecupererListerTarifs() {
        return tarifRepository.findAll();
    }

    public ResponseEntity<?> ajouterTarif( @RequestBody Tarif tarif) {
            Tarif art = new Tarif(tarif.getDateDebut(), tarif.getDateFin(),tarif.getMontant(),tarif.getArticle(),tarif.getFournisseur());
        System.out.println(tarif.getDateDebut());
        System.out.println(tarif.getDateFin());
            return new ResponseEntity<>(tarifRepository.save(art), HttpStatus.OK);

    }
    public ResponseEntity<?> modifierTarif(@PathVariable("id") String id, @RequestBody Tarif tarif) {
        Optional<Tarif> tarifOptional = tarifRepository.findById(id);
        if (tarifOptional.isPresent()) {
            Tarif tarif2 = tarifOptional.get();
            tarif2.setDateDebut(tarif.getDateDebut());
            tarif2.setDateFin(tarif.getDateFin());
            tarif2.setMontant(tarif.getMontant());
            tarif2.setArticle(tarif.getArticle());
            tarif2.setFournisseur(tarif.getFournisseur());
            return new ResponseEntity<>(tarifRepository.save(tarif2), HttpStatus.OK);
        } else
            return ResponseEntity.badRequest().body("Erreur d'ajout ");

    }

    public ResponseEntity<?> supprimerTarif(@PathVariable("id") String id) {
        try {
            tarifRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception a) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
