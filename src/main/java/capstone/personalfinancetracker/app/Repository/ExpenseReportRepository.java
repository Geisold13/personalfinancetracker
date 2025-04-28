package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.ExpenseReport;
import capstone.personalfinancetracker.app.Entities.IncomeReport;
import capstone.personalfinancetracker.app.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.ArrayList;
import java.util.Optional;

/**
 * ExpenseReportRepository is an interface that extends JpaRepository and helps perform
 * CRUD operations on the table connected to the ExpenseReport Entity.
 */
public interface ExpenseReportRepository extends JpaRepository<ExpenseReport, Long> {

    boolean existsByExpenseReportNameAndExpenseReportUser(String expenseReportName, User user);

    Optional<ExpenseReport> findByExpenseReportNameAndExpenseReportUser(String expenseReportName, User user);

    Optional<ArrayList<ExpenseReport>> findAllByExpenseReportUser(User user);

    Optional<ExpenseReport> findByExpenseReportIdAndExpenseReportUser(int expenseReportId, User user);
}
