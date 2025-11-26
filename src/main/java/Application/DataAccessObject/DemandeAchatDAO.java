package Application.DataAccessObject;


import Application.Models.*;
import Application.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Component
public class DemandeAchatDAO {

    @Autowired
    private DemandeAchatRepository demandeAchatRepository;


    @Autowired
    private DemandeAchatCorpsRepository demandeAchatCorpsRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private TarifRepository tarifRepository;

    @Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private BonCommandeRepository bonCommandeRepository;

    private boolean stop = false;

    private boolean stopBudetBoucle = false;


    public Collection<DemandeAchat> RecupererDemandeAchat() {
        return demandeAchatRepository.findAll();
    }

    public boolean checkBetween(LocalDate dateToCheck, LocalDate startDate, LocalDate endDate) {
        return dateToCheck.compareTo(startDate) >= 0 && dateToCheck.compareTo(endDate) <= 0;
    }

    public ResponseEntity<?> ajouterDemandeAchat(@RequestBody DemandeAchat demandeAchat) {
        List<Tarif> tarifList = tarifRepository.findAll();
        List<DemandeAchatCorps> demandeAchatCorpsList = new ArrayList<>();
        int i = 0;

        do {
            boolean cheCkValidateDate = checkBetween(demandeAchat.getDateDA(), tarifList.get(i).getDateDebut(), tarifList.get(i).getDateFin());
            boolean tarifValide = tarifList.get(i).getFournisseur().getId().equals(demandeAchat.getFournisseur().getId());
            if (cheCkValidateDate && tarifValide) {
                stop = true;
                DemandeAchat demandeAchat1 = new DemandeAchat(demandeAchat.getNumDA(), demandeAchat.getDateDA(), demandeAchat.getFournisseur(), demandeAchat.getDemandeAchatCorpsList());
                demandeAchat1.setDemandeAchatCorpsList(demandeAchatCorpsList);
                demandeAchat1.setEtat("En attente");
                return new ResponseEntity<>(demandeAchatRepository.save(demandeAchat1), HttpStatus.OK);
            } else {
                i++;
            }
        } while (i < tarifList.size() || stop == true);

        return ResponseEntity.badRequest().body("Erreur d'ajout !!!");
    }

    public ResponseEntity<?> ajouterDemandeAchatCorps(@PathVariable("id") String id, @RequestBody DemandeAchatCorps demandeAchatCorps) {
        Optional<DemandeAchat> demandeAchatOptional = demandeAchatRepository.findById(id);
        List<Budget> budgetList = budgetRepository.findAll();
        List<Tarif> tarifList = tarifRepository.findAll();

        if (demandeAchatOptional.isPresent()) {
            DemandeAchat demandeA = demandeAchatOptional.get();
            int j = 0;
            do {
                Fournisseur F = budgetList.get(j).getFournisseur();
                boolean validateFournisseur = F.getId().equals(demandeA.getFournisseur().getId());
                long qteGetted = demandeAchatCorps.getQte();
                long qteGettedF = budgetList.get(j).getQteBudget();
                boolean validateQte = qteGettedF >= qteGetted;

                if (validateQte && validateFournisseur) {
                    int i = 0;

                    do {
                        Article artCheck = tarifList.get(i).getArticle();
                        Article ArticleSaved = demandeAchatCorps.getArticlee();
                        boolean cheCkValidateDate = checkBetween(demandeA.getDateDA(), tarifList.get(i).getDateDebut(), tarifList.get(i).getDateFin());
                        boolean tarifValide = tarifList.get(i).getFournisseur().getId().equals(demandeA.getFournisseur().getId());
                        if (artCheck.getId().equals(ArticleSaved.getId()) && cheCkValidateDate && tarifValide) {
                            long prix = demandeAchatCorps.getQte() * tarifList.get(i).getMontant();
                            DemandeAchatCorps demandeAC = new DemandeAchatCorps(demandeAchatCorps.getArticlee(), demandeAchatCorps.getQte());
                            demandeAC.setPrix(prix);
                            demandeAC.setDemandeAchat(demandeA);
                            demandeA.getDemandeAchatCorpsList().add(demandeAC);
                            demandeAchatCorpsRepository.save(demandeAC);
                            stop = true;
                            return new ResponseEntity<>(demandeAchatRepository.save(demandeA), HttpStatus.OK);
                        } else {
                            i++;
                        }
                    }
                    while (i < tarifList.size() || stop == true);

                } else {
                    j++;
                }
            } while (j < budgetList.size() || stopBudetBoucle == true);
        }
        return ResponseEntity.badRequest().body("Erreur d'ajout !!!");
    }


    public List<DemandeAchatCorps> ListerDemandeCorps(@PathVariable("id") String id) {
        Optional<DemandeAchat> demandeAchatOptional = demandeAchatRepository.findById(id);
        List<DemandeAchatCorps> demandeAchatCorpsList = new ArrayList<>();
        if (demandeAchatOptional.isPresent()) {
            demandeAchatCorpsList = demandeAchatOptional.get().getDemandeAchatCorpsList();
        }
        return demandeAchatCorpsList;
    }


    public ResponseEntity<?> supprimerDemandeAchat(@PathVariable("id") String id) {
        try {
            demandeAchatRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception b) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    public ResponseEntity<?> ModifierdemandeAchat(@PathVariable("id") String id, @RequestBody DemandeAchat demandeAchat) {
        List<Tarif> tarifList = tarifRepository.findAll();
        Optional<DemandeAchat> demandeAchatOptional = demandeAchatRepository.findById(id);
        int i = 0;
        if (demandeAchatOptional.isPresent()) {
            DemandeAchat DToUpdate = demandeAchatOptional.get();
            do {
                boolean cheCkValidateDate = checkBetween(demandeAchat.getDateDA(), tarifList.get(i).getDateDebut(), tarifList.get(i).getDateFin());
                boolean tarifValide = tarifList.get(i).getFournisseur().getId().equals(demandeAchat.getFournisseur().getId());
                if (cheCkValidateDate && tarifValide) {
                    stop = true;
                    DToUpdate.setNumDA(demandeAchat.getNumDA());
                    DToUpdate.setDateDA(demandeAchat.getDateDA());
                    DToUpdate.setFournisseur(demandeAchat.getFournisseur());
                    DToUpdate.setEtat(DToUpdate.getEtat());
                    DToUpdate.setDemandeAchatCorpsList(DToUpdate.getDemandeAchatCorpsList());
                    return new ResponseEntity<>(demandeAchatRepository.save(DToUpdate), HttpStatus.OK);
                } else {
                    i++;
                }
            } while (i < tarifList.size() || stop == true);
        } else {
            return ResponseEntity.badRequest().body("Erreur de modification !!!");
        }
        return ResponseEntity.ok("Modification faite !!!");

    }


    public ResponseEntity<?> ModifierDAChatCorps(@PathVariable("id") String id, @PathVariable("idAchactC") String idAchactC, @RequestBody DemandeAchatCorps demandeAchatCorps) {
        Optional<DemandeAchat> demandeAchatOptional = demandeAchatRepository.findById(id);
        Optional<DemandeAchatCorps> demandeAchatCorpsOptional = demandeAchatCorpsRepository.findById(idAchactC);
        List<Budget> budgetList = budgetRepository.findAll();
        List<Tarif> tarifList = tarifRepository.findAll();
        if (demandeAchatOptional.isPresent()) {
            DemandeAchat demandeA = demandeAchatOptional.get();
            DemandeAchatCorps demandeAchatC = demandeAchatCorpsOptional.get();
            int j = 0;
            do {
                Fournisseur F = budgetList.get(j).getFournisseur();
                boolean validateFournisseur = F.getId().equals(demandeA.getFournisseur().getId());
                long qteGetted = demandeAchatCorps.getQte();
                long qteGettedF = budgetList.get(j).getQteBudget();
                boolean validateQte = qteGettedF >= qteGetted;

                if (validateQte && validateFournisseur) {
                    int i = 0;

                    do {
                        Article artCheck = tarifList.get(i).getArticle();
                        Article ArticleSaved = demandeAchatCorps.getArticlee();
                        boolean cheCkValidateDate = checkBetween(demandeA.getDateDA(), tarifList.get(i).getDateDebut(), tarifList.get(i).getDateFin());
                        boolean tarifValide = tarifList.get(i).getFournisseur().getId().equals(demandeA.getFournisseur().getId());
                        if (artCheck.getId().equals(ArticleSaved.getId()) && cheCkValidateDate && tarifValide) {
                            long prix = demandeAchatCorps.getQte() * tarifList.get(i).getMontant();
                            demandeAchatC.setArticlee(demandeAchatCorps.getArticlee());
                            demandeAchatC.setQte(demandeAchatCorps.getQte());
                            demandeAchatC.setPrix(prix);
                            demandeAchatC.setDemandeAchat(demandeA);
                            demandeAchatCorpsRepository.save(demandeAchatC);
                            stop = true;
                            return new ResponseEntity<>(demandeAchatRepository.save(demandeA), HttpStatus.OK);
                        } else {
                            i++;
                        }
                    }
                    while (i < tarifList.size() || stop == true);

                } else {
                    j++;
                }
            } while (j < budgetList.size() || stopBudetBoucle == true);
        }
        return ResponseEntity.badRequest().body("Erreur d'ajout !!!");
    }


    public ResponseEntity<?> TraiterdemandeAchat(@PathVariable("id") String id, @RequestBody DemandeAchat demandeAchat) {
        Optional<DemandeAchat> optionalDemandeAchat = demandeAchatRepository.findById(id);
        if (optionalDemandeAchat.isPresent()) {
            DemandeAchat dAchatGetted = optionalDemandeAchat.get();
            if (demandeAchat.getEtat().equals("Accepté")) {
                BonCommande bonCommande = new BonCommande();
                bonCommande.setDemandeAchat(dAchatGetted);
                bonCommandeRepository.save(bonCommande);
                dAchatGetted.setEtat(demandeAchat.getEtat());
            } else
                dAchatGetted.setEtat(demandeAchat.getEtat());
            return new ResponseEntity<>(demandeAchatRepository.save(dAchatGetted), HttpStatus.OK);
        }
        return ResponseEntity.ok("Acceptation s'effectue avec succés!!");
    }


    public Collection<BonCommande> RecupererBonCommande() {
        return bonCommandeRepository.findAll();
    }

  


}







