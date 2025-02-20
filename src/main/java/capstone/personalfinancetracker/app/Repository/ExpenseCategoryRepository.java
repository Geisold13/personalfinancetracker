package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.ExpenseCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseCategoryRepository extends JpaRepository<ExpenseCategory, Long> {
}
