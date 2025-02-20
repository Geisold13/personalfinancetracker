package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.BudgetCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetCategoryRepository extends JpaRepository<BudgetCategory, Long> {
}
