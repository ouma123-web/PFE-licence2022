package Application.Services;

import Application.DataAccessObject.GestionTarifDAO;
import Application.Models.Tarif;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collection;

@Service
public class GestionTarifService {

    @Autowired
    private GestionTarifDAO gestionTarifDAO;


    public Collection<Tarif> RecupererListerTarifs() {
        return gestionTarifDAO.RecupererListerTarifs();
    }

    public ResponseEntity<?> ajouterTarif(@RequestBody Tarif tarif) {
        return gestionTarifDAO.ajouterTarif(tarif);
    }

    public ResponseEntity<?> modifierTarif(@PathVariable("id") String id, @RequestBody Tarif tarif) {
        return gestionTarifDAO.modifierTarif(id, tarif);
    }

    public ResponseEntity<?> supprimerTarif(@PathVariable("id") String id) {
        return this.gestionTarifDAO.supprimerTarif(id);
    }
}
