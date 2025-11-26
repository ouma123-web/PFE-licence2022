package Application.Services;

import Application.DataAccessObject.GestionElementFacturationDAO;
import Application.Models.ElementFacturation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collection;

@Service
public class GestionElementFacturationService {


    @Autowired
    private GestionElementFacturationDAO gestionElementFacturationDAO;


    public Collection<ElementFacturation> RecupererListerElementFacturation() {
        return gestionElementFacturationDAO.RecupererListerElementFacturation();
    }

    public ResponseEntity<?> ajouterElementFacturation(@RequestBody ElementFacturation elementFacturation) {
        return gestionElementFacturationDAO.ajouterElementFacturation(elementFacturation);
    }

    public ResponseEntity<?> modifierElementFacturation(@PathVariable("id") String id, @RequestBody ElementFacturation elementFacturation) {
        return gestionElementFacturationDAO.modifierElementFacturation(id, elementFacturation);
    }

    public ResponseEntity<?> supprimerElementFacturation(@PathVariable("id") String id) {
        return this.gestionElementFacturationDAO.supprimerElementFacturation(id);
    }
}
