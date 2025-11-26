package Application.DataAccessObject;

import Application.Models.Budget;
import Application.Models.Tarif;
import Application.Repository.BudgetRepository;
import Application.Repository.TarifRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Component
public class GestionBudgetDAO {

    @Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private TarifRepository tarifRepository;

   private boolean stop = false;


    public Collection<Budget> RecupererListerBudgets() {
        return budgetRepository.findAll();
    }


    public boolean checkBetween(LocalDate dateToCheck, LocalDate startDate, LocalDate endDate) {
        return dateToCheck.compareTo(startDate) >= 0 && dateToCheck.compareTo(endDate) <= 0;
    }


    public ResponseEntity<?> ajouterBudget(@RequestBody Budget budget) {
        List<Tarif> tarifList = tarifRepository.findAll();
        int i = 0;
        do {
            if ((tarifList.get(i).getFournisseur().getId().equals((budget.getFournisseur().getId()))) && (tarifList.get(i).getArticle().getId().equals(budget.getArticle().getId())) &&checkBetween(budget.getDateBudget(), tarifList.get(i).getDateDebut(), tarifList.get(i).getDateFin())) {
                stop = true;
                budget.setMntGeneral(budget.getQteBudget() * tarifList.get(i).getMontant());
                Budget bud = new Budget(budget.getDateBudget(), budget.getQteBudget(), budget.getMntGeneral(), budget.getArticle(), budget.getFournisseur());
                return new ResponseEntity<>(budgetRepository.save(bud), HttpStatus.OK);
            } else
            {
                stop = false;
                i++;
            }
        } while (i < tarifList.size() || stop == true);
        return ResponseEntity.ok().body("Ajout s'effectue avec succées");
    }

    public ResponseEntity<?> modifierBudget(@PathVariable("id") String id, @RequestBody Budget budget) {
        Optional<Budget> budgetOptinal = budgetRepository.findById(id);
        List<Tarif> tarifList = tarifRepository.findAll();
        if(budgetOptinal.isPresent()) {
            Budget b = budgetOptinal.get();
            int i = 0;
            do {
                if ((tarifList.get(i).getFournisseur().getId().equals((budget.getFournisseur().getId()))) && (tarifList.get(i).getArticle().getId().equals(budget.getArticle().getId())) &&checkBetween(budget.getDateBudget(), tarifList.get(i).getDateDebut(), tarifList.get(i).getDateFin())) {
                    stop = true;
                    b.setMntGeneral(budget.getQteBudget() * tarifList.get(i).getMontant());
                    b.setDateBudget(budget.getDateBudget());
                    b.setQteBudget(budget.getQteBudget());
                    b.setFournisseur(budget.getFournisseur());
                    b.setArticle(budget.getArticle());
                    return new ResponseEntity<>(budgetRepository.save(b), HttpStatus.OK);
                } else {
                    stop = false;
                    i++;
                }
            } while (i < tarifList.size() || stop == true);
        }
        return ResponseEntity.ok().body("Modification s'effectue avec succées");


    }

    public ResponseEntity<?> supprimerBudget(@PathVariable("id") String id) {
        try {
            budgetRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception b) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
