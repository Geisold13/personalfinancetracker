package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.BudgetCategory;
import capstone.personalfinancetracker.app.Entities.ExpenseCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.ArrayList;
import java.util.Optional;

public interface ExpenseCategoryRepository extends JpaRepository<ExpenseCategory, Integer> {

    @Query("SELECT c FROM ExpenseCategory c")
    Optional<ArrayList<ExpenseCategory>> findAllExpenseCategories();
}
