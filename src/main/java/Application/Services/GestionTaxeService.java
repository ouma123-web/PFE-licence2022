package Application.Services;

import Application.DataAccessObject.GestionTaxeDAO;
import Application.Models.Taxe;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collection;

@Service
public class GestionTaxeService {
    @Autowired
    private GestionTaxeDAO gestionTaxeDAO;

    public Collection<Taxe> RecupererListerTaxes() {
        return gestionTaxeDAO.RecupererListerTaxes();
    }

    public ResponseEntity<?> ajouterTaxe(@RequestBody Taxe taxe) {
        return gestionTaxeDAO.ajouterTaxe(taxe);
    }

    public ResponseEntity<?> modifierTaxe(@PathVariable("id") String id, @RequestBody Taxe taxe) {
        return gestionTaxeDAO.modifierTaxe(id, taxe);
    }

    public ResponseEntity<?> supprimerTaxe(@PathVariable("id") String id) {
        return this.gestionTaxeDAO.supprimerTaxe(id);
    }
}
