package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.BudgetCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.lang.NonNullApi;

import java.util.ArrayList;
import java.util.Optional;

public interface BudgetCategoryRepository extends JpaRepository<BudgetCategory, Integer> {

    @Query("SELECT c FROM BudgetCategory c")
    Optional<ArrayList<BudgetCategory>> findAllBudgetCategories();
}
