package Application.Repository;

import Application.Models.Budget;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface BudgetRepository extends MongoRepository<Budget, String> {
}
