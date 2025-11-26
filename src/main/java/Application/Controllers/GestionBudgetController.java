package Application.Controllers;

import Application.Models.Budget;
import Application.Services.GestionBudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/GestionAchat")
public class GestionBudgetController {

    @Autowired
    GestionBudgetService gestionBudgetService;

    @GetMapping("/ListeBudgets")
    public Collection<Budget> RecupererListerBudgets() {
        return gestionBudgetService.RecupererListerBudgets();
    }

    @PostMapping("/AjouterBudget")
    public ResponseEntity<?> ajouterBudget(@RequestBody Budget budget) {
        return gestionBudgetService.ajouterBudget(budget);
    }

    @PutMapping("/ModifierBudget/{id}")
    public ResponseEntity<?> modifierBudget(@PathVariable("id") String id, @RequestBody Budget budget) {
        return gestionBudgetService.modifierBudget(id, budget);
    }

    @DeleteMapping("/SupprimerBudget/{id}")
    public ResponseEntity<?> supprimerTarif(@PathVariable("id") String id) {
        return this.gestionBudgetService.supprimerBudget(id);
    }

}
