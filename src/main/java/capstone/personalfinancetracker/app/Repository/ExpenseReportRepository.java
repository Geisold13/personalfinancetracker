package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.ExpenseReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseReportRepository extends JpaRepository<ExpenseReport, Long> {
}
