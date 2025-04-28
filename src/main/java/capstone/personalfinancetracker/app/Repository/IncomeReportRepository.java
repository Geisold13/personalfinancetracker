package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.IncomeReport;
import capstone.personalfinancetracker.app.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.ArrayList;
import java.util.Optional;

/**
 * IncomeReportRepository is an interface that extends JpaRepository and helps perform
 * CRUD operations on the table connected to the IncomeReport Entity.
 */
public interface IncomeReportRepository extends JpaRepository<IncomeReport, Long> {

    boolean existsByIncomeReportNameAndIncomeReportUser(String incomeReportName, User user);

    Optional<IncomeReport> findByIncomeReportNameAndIncomeReportUser(String incomeReportName, User user);

    Optional<ArrayList<IncomeReport>> findAllByIncomeReportUser(User user);

    Optional<IncomeReport> findByIncomeReportIdAndIncomeReportUser(int incomeReportId, User user);
}
