package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.ExpenseReport;
import capstone.personalfinancetracker.app.Entities.ExpenseStream;
import capstone.personalfinancetracker.app.Entities.IncomeReport;
import capstone.personalfinancetracker.app.Entities.IncomeStream;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * ExpenseStreamRepository is an interface that extends JpaRepository and helps perform
 * CRUD operations on the table connected to the ExpenseStream Entity.
 */
public interface ExpenseStreamRepository extends JpaRepository<ExpenseStream, Long> {

    List<ExpenseStream> findAllByExpenseReport(ExpenseReport report);
}
