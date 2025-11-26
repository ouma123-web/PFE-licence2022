package Application.Services;

import Application.DataAccessObject.DemandeAchatDAO;
import Application.Models.BonCommande;
import Application.Models.DemandeAchat;
import Application.Models.DemandeAchatCorps;
import Application.Models.Tarif;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class DemandeAchatService {

    @Autowired
    private DemandeAchatDAO demandeAchatDAO;

    public Collection<DemandeAchat> RecupererDemandeAchat() {
        return demandeAchatDAO.RecupererDemandeAchat();
    }

    public ResponseEntity<?> ajouterDemandeAchat(@RequestBody DemandeAchat demandeAchat) {
        return this.demandeAchatDAO.ajouterDemandeAchat(demandeAchat);
    }

    public ResponseEntity<?> supprimerDemandeAchat(@PathVariable("id") String id) {
        return this.demandeAchatDAO.supprimerDemandeAchat(id);
    }

    public ResponseEntity<?> ajouterDemandeAchatCorps(@PathVariable("id") String id, @RequestBody DemandeAchatCorps demandeAchatCorps) {
        return this.demandeAchatDAO.ajouterDemandeAchatCorps(id, demandeAchatCorps);
    }

    public List<DemandeAchatCorps> ListerDemandeCorps(@PathVariable("id") String id) {
        return this.demandeAchatDAO.ListerDemandeCorps(id);
    }

    public ResponseEntity<?> ModifierdemandeAchat(@PathVariable("id") String id, @RequestBody DemandeAchat demandeAchat) {
        return this.demandeAchatDAO.ModifierdemandeAchat(id, demandeAchat);
    }

    public ResponseEntity<?> ModifierDAChatCorps(@PathVariable("id") String id, @PathVariable("idAchactC") String idAchactC, @RequestBody DemandeAchatCorps demandeAchatCorps) {
        return this.demandeAchatDAO.ModifierDAChatCorps(id, idAchactC, demandeAchatCorps);
    }

    public ResponseEntity<?> TraiterdemandeAchat(@PathVariable("id") String id, @RequestBody DemandeAchat demandeAchat) {
        return this.demandeAchatDAO.TraiterdemandeAchat(id, demandeAchat);
    }

    public Collection<BonCommande> RecupererBonCommande() {
        return this.demandeAchatDAO.RecupererBonCommande();
    }


}