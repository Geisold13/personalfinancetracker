package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.BudgetReport;
import capstone.personalfinancetracker.app.Entities.ExpenseReport;
import capstone.personalfinancetracker.app.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.ArrayList;
import java.util.Optional;

/**
 * BudgetReportRepository is an interface that extends JpaRepository and helps perform
 * CRUD operations on the table connected to the BudgetReport Entity.
 */
public interface BudgetReportRepository extends JpaRepository<BudgetReport, Long> {

    boolean existsByBudgetReportNameAndBudgetReportUser(String budgetReportName, User user);

    Optional<BudgetReport> findByBudgetReportNameAndBudgetReportUser(String budgetReportName, User user);

    Optional<ArrayList<BudgetReport>> findAllByBudgetReportUser(User user);

    Optional<BudgetReport> findByBudgetReportIdAndBudgetReportUser(int budgetReportId, User user);
}
