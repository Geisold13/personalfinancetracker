package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.IncomeReport;
import capstone.personalfinancetracker.app.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.ArrayList;
import java.util.Optional;

public interface IncomeReportRepository extends JpaRepository<IncomeReport, Long> {

    boolean existsByIncomeReportNameAndIncomeReportUser(String incomeReportName, User user);

    Optional<IncomeReport> findByIncomeReportName(String incomeReportName);

    Optional<ArrayList<IncomeReport>> findAllByIncomeReportUser(User user);

    IncomeReport findByIncomeReportId(int incomeReportId);
}
