package Application.Services;

import Application.DataAccessObject.GestionBudgetDAO;
import Application.Models.Budget;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collection;

@Service
public class GestionBudgetService {

    @Autowired
    private GestionBudgetDAO gestionBudgetDAO;

    public Collection<Budget> RecupererListerBudgets() {
        return gestionBudgetDAO.RecupererListerBudgets();
    }

    public ResponseEntity<?> ajouterBudget(@RequestBody Budget budget) {
        return gestionBudgetDAO.ajouterBudget(budget);
    }

    public ResponseEntity<?> modifierBudget(@PathVariable("id") String id, @RequestBody Budget budget) {
        return gestionBudgetDAO.modifierBudget(id, budget);
    }

    public ResponseEntity<?> supprimerBudget(@PathVariable("id") String id) {
        return this.gestionBudgetDAO.supprimerBudget(id);
    }
}
