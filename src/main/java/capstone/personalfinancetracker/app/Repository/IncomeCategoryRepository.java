package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.BudgetCategory;
import capstone.personalfinancetracker.app.Entities.IncomeCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.ArrayList;
import java.util.Optional;

public interface IncomeCategoryRepository extends JpaRepository<IncomeCategory, Integer> {

    @Query("SELECT c FROM IncomeCategory c")
    Optional<ArrayList<IncomeCategory>> findAllIncomeCategories();
}
