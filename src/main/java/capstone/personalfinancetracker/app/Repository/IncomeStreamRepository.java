package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.IncomeStream;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncomeStreamRepository extends JpaRepository<IncomeStream, Long> {
}
