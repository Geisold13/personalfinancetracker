package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.IncomeReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncomeReportRepository extends JpaRepository<IncomeReport, Long> {
}
