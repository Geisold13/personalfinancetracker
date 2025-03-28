package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.IncomeReport;
import capstone.personalfinancetracker.app.Entities.IncomeStream;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface IncomeStreamRepository extends JpaRepository<IncomeStream, Long> {

    List<IncomeStream> findAllByIncomeReport(IncomeReport report);
}
