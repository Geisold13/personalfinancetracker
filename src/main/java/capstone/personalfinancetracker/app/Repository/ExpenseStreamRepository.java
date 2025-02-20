package capstone.personalfinancetracker.app.Repository;

import capstone.personalfinancetracker.app.Entities.ExpenseStream;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseStreamRepository extends JpaRepository<ExpenseStream, Long> {
}
