package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.BudgetReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetReportRepository extends JpaRepository<BudgetReport, Long> {
}
