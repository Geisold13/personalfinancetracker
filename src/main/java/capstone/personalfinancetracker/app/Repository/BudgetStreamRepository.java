package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.BudgetReport;
import capstone.personalfinancetracker.app.Entities.BudgetStream;
import capstone.personalfinancetracker.app.Entities.ExpenseReport;
import capstone.personalfinancetracker.app.Entities.ExpenseStream;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * BudgetStreamRepository is an interface that extends JpaRepository and helps perform
 * CRUD operations on the table connected to the BudgetStream Entity.
 */
public interface BudgetStreamRepository extends JpaRepository<BudgetStream, Long> {

    List<BudgetStream> findAllByBudgetReport(BudgetReport report);
}
