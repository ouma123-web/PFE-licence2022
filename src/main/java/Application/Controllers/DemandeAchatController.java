package Application.Controllers;


import Application.Models.BonCommande;
import Application.Models.DemandeAchat;
import Application.Models.DemandeAchatCorps;
import Application.Services.DemandeAchatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/GestionAchat")
public class DemandeAchatController {

    @Autowired
    private DemandeAchatService demandeAchatService;


    @PostMapping("AjouterDemandeAchat")
    public ResponseEntity<?> ajouterDemandeAchat(@RequestBody DemandeAchat demandeAchat) {
        return this.demandeAchatService.ajouterDemandeAchat(demandeAchat);
    }

    @GetMapping("ListerAllDAchat")
    public Collection<DemandeAchat> RecupererDemandeAchat() {
        return demandeAchatService.RecupererDemandeAchat();
    }

    @DeleteMapping("/SupprimerDemandeAchat/{id}")
    public ResponseEntity<?> supprimerDemandeAchat(@PathVariable("id") String id) {
        return this.demandeAchatService.supprimerDemandeAchat(id);
    }

    @PutMapping("AjouterDemandeAchatCors/{id}")
    public ResponseEntity<?> ajouterDemandeAchatCorps(@PathVariable("id") String id,@RequestBody DemandeAchatCorps demandeAchatCorps) {
        return this.demandeAchatService.ajouterDemandeAchatCorps(id,demandeAchatCorps);
    }

    @GetMapping("ListerDemandeCorps/{id}")
    public List<DemandeAchatCorps> ListerDemandeCorps(@PathVariable("id") String id) {
        return this.demandeAchatService.ListerDemandeCorps(id);
    }

    @PutMapping("ModifierDemandeAchat/{id}")
    public ResponseEntity<?> ModifierdemandeAchat(@PathVariable("id") String id, @RequestBody DemandeAchat demandeAchat) {
        return this.demandeAchatService.ModifierdemandeAchat(id,demandeAchat);
    }

    @PutMapping("ModifierDemandeAchatCorps/{id}/{idAchactC}")
    public ResponseEntity<?> ModifierDAChatCorps(@PathVariable("id") String id,@PathVariable("idAchactC") String idAchactC,@RequestBody DemandeAchatCorps demandeAchatCorps) {
        return this.demandeAchatService.ModifierDAChatCorps(id,idAchactC,demandeAchatCorps);
    }


    @PutMapping("TraiterDAchat/{id}")
    public ResponseEntity<?> TraiterdemandeAchat(@PathVariable("id") String id, @RequestBody DemandeAchat demandeAchat) {
        return this.demandeAchatService.TraiterdemandeAchat(id,demandeAchat);
    }


    @GetMapping("GetAllBonCommande")
    public Collection<BonCommande> RecupererBonCommande() {
        return this.demandeAchatService.RecupererBonCommande();
    }





}
