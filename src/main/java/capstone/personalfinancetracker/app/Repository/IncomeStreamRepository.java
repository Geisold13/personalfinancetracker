package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.IncomeReport;
import capstone.personalfinancetracker.app.Entities.IncomeStream;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


/**
 * IncomeStreamRepository is an interface that extends JpaRepository and helps perform
 * CRUD operations on the table connected to the IncomeStream Entity.
 */
public interface IncomeStreamRepository extends JpaRepository<IncomeStream, Long> {

    List<IncomeStream> findAllByIncomeReport(IncomeReport report);
}
