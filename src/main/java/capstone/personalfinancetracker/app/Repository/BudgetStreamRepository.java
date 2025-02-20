package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.BudgetStream;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetStreamRepository extends JpaRepository<BudgetStream, Long> {
}
